package com.mu3az.reposapp.data.data_source.local.dummy

import com.github.javafaker.Faker
import com.mu3az.reposapp.ui.models.DetailsUIModel
import com.mu3az.reposapp.ui.models.IssueUIMdel
import com.mu3az.reposapp.ui.models.RepositoryUIModel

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
            language = faker.name().username(),
            forks = (0..99999).random()
        )
    }
    val Details =
        DetailsUIModel(
            imageUrl = "",
            repositoryName = faker.app().name(),
            starsNumber = (0..99999).random(),
            language = faker.programmingLanguage().name(),
            forkNumber = (0..99999).random(),
            description = faker.lorem().sentence(),
            owner = faker.app().name()
        )

    val Issues=List(20){
        IssueUIMdel(
            name = faker.lorem().words(5).joinToString(),
            date = faker.date().toString(),
            isOpend = faker.app().name()

        )
    }
}