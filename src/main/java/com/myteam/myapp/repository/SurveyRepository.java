package com.myteam.myapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Survey;

@Repository
public interface SurveyRepository extends JpaRepository<Survey, Integer> {

}