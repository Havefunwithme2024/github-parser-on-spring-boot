package com.example.GitTrending.RepositoryLogic;

import com.example.GitTrending.Model.RepositoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends JpaRepository<RepositoryModel, Integer> {

}
