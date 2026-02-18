package com.example.GitTrending.ServiceLog;

import com.example.GitTrending.Model.RepositoryModel;
import com.example.GitTrending.RepositoryLogic.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceLogic {

    @Autowired
    private Repo repositoryRepo;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<RepositoryModel> fetch() {
        String url = "https://api.github.com/search/repositories?q=stars:>1000&sort=stars&order=desc&per_page=10";
        String response = restTemplate.getForObject(url, String.class);

        List<RepositoryModel> result = new ArrayList<>();
        if (response == null || !response.contains("\"items\"")) {
            return result;
        }
        String itemsStr = response.split("\"items\"\\s*:\\s*\\[", 2)[1];
        itemsStr = itemsStr.substring(0, itemsStr.lastIndexOf("]"));
        String[] repos = itemsStr.split("\\},\\{");
        for (String repoStr : repos) {
            repoStr = repoStr.replaceAll("^\\{", "").replaceAll("}$", "");
            RepositoryModel model = new RepositoryModel();
            String description = extractField(repoStr, "description");
            model.setDescription(description.equals("null") ? "No description" : description);
            String stars = extractField(repoStr, "stargazers_count");
            model.setStars(stars.isEmpty() ? 0 : Integer.parseInt(stars));
            String author = extractField(repoStr, "login");
            model.setAuthor(author.isEmpty() ? "Unknown" : author);
            String priv = extractField(repoStr, "private");
            model.setOpen(priv.isEmpty() ? true : !Boolean.parseBoolean(priv));
            String views = extractField(repoStr, "watchers_count");
            model.setViews(views.isEmpty() ? 0 : Integer.parseInt(views));
            repositoryRepo.save(model);
            result.add(model);
        }
        return result;
    }
    private String extractField(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*";
        int index = json.indexOf(pattern);
        if (index == -1) return "";
        int start = index + pattern.length();
        char c = json.charAt(start);
        if (c == '"') {
            int end = json.indexOf('"', start + 1);
            if (end == -1) return "";
            return json.substring(start + 1, end);
        } else {
            int end = start;
            while (end < json.length() && ",}".indexOf(json.charAt(end)) == -1) end++;
            return json.substring(start, end).trim();
        }
    }

    public RepositoryModel getById(int id) {
        return repositoryRepo.findById(id).orElse(null);
    }
}


