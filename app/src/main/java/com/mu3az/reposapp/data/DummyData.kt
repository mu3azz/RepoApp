package com.mu3az.reposapp.data

import com.github.javafaker.Faker
import com.mu3az.reposapp.R

object DummyData {
    private val faker= Faker()
    val Repositorys =List(20){
        RepositoryUIModel(
            id = (10000..99999).random(),
            name = faker.app().name(),
            owner = faker.name().username(),
            description = faker.lorem().sentence(),
            stars = (0..99999).random(),
            avatarRes = "R.drawable.google_color_svgrepo_com",
            language =faker.name().username() ,
            forks = (0..99999).random()
        )
    }
    val Details =
        DetailsDataClass(
            imageUrl = "",
            repositoryName = faker.app().name(),
            starsNumber = (0..99999).random(),
            language = faker.programmingLanguage().name(),
            forkNumber = (0..99999).random(),
            description =  faker.lorem().sentence()
        )

    val Issues=List(20){
        IssueDataClass(
            name =  faker.lorem().words(5).joinToString(),
            date = faker.date().toString(),
            isOpend = Faker().bool().bool()

        )
    }
}