package com.pogreb.favorite.presentation.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pogreb.design.R
import com.pogreb.design.component.CourseCard
import com.pogreb.design.theme.AppTheme
import com.pogreb.favorite.domain.entity.FavoriteCourse


@Composable
internal fun FavoriteContent(
    modifier: Modifier = Modifier,
    courses: List<FavoriteCourse>,
    onFavoriteClick: (Long) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Title()

        if (courses.isEmpty()) {
            EmptyList()
        }

        CoursesList(
            modifier = Modifier
                .weight(1f),
            courses = courses,
            onFavoriteClick = onFavoriteClick,
        )
    }
}

@Composable
private fun Title() {
    Text(
        text = stringResource(R.string.title_favorite),
        modifier = Modifier
            .padding(bottom = 16.dp),
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.titleLarge,
    )
}

@Composable
private fun EmptyList() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.background,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.body_empty_list),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

@Composable
private fun CoursesList(
    modifier: Modifier = Modifier,
    courses: List<FavoriteCourse>,
    onFavoriteClick: (Long) -> Unit,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(
            items = courses,
            key = { course -> course.id },
        ) { course ->
            CourseCard(
                rate = course.rate,
                hasLike = course.hasLike,
                publishDate = course.publishDate,
                title = course.title,
                text = course.text,
                price = course.price,
                onFavoriteClick = { onFavoriteClick(course.id) },
                onDetailClick = {},
            )
        }
    }
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFF151515
)
@Composable
private fun PreviewFavoriteContent() {
    AppTheme {
        FavoriteContent(
            modifier = Modifier,
            courses = listOf(
                FavoriteCourse(
                    id = 100,
                    title = "Java-разработчик с нуля",
                    text = "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
                    price = "999",
                    rate = "4.9",
                    startDate = "2024-05-22",
                    hasLike = false,
                    publishDate = "2024-02-02"
                ),
                FavoriteCourse(
                    id = 101,
                    title = "3D-дженералист",
                    text = "Освой профессию 3D-дженералиста и стань универсальным специалистом, который умеет создавать 3D-модели, текстуры и анимации, а также может строить карьеру в геймдеве, кино, рекламе или дизайне.",
                    price = "12000",
                    rate = "3.9",
                    startDate = "2024-09-10",
                    hasLike = false,
                    publishDate = "2024-01-20"
                ),
                FavoriteCourse(
                    id = 102,
                    title = "Python Advanced. Для продвинутых",
                    text = "Вы узнаете, как разрабатывать гибкие и высокопроизводительные серверные приложения на языке Kotlin. Преподаватели на вебинарах покажут пример того, как разрабатывается проект маркетплейса: от идеи и постановки задачи – до конечного решения",
                    price = "1299",
                    rate = "4.3",
                    startDate = "2024-10-12",
                    hasLike = true,
                    publishDate = "2024-08-10"
                ),
                FavoriteCourse(
                    id = 103,
                    title = "Системный аналитик",
                    text = "Освоите навыки системной аналитики с нуля за 9 месяцев. Будет очень много практики на реальных проектах, чтобы вы могли сразу стартовать в IT.",
                    price = "1199",
                    rate = "4.5",
                    startDate = "2024-04-15",
                    hasLike = false,
                    publishDate = "2024-01-13"
                ),
                FavoriteCourse(
                    id = 104,
                    title = "Аналитик данных",
                    text = "В этом уроке вы узнаете, кто такой аналитик данных и какие задачи он решает. А главное — мы расскажем, чему вы научитесь по завершении программы обучения профессии «Аналитик данных».",
                    price = "899",
                    rate = "4.7",
                    startDate = "2024-06-20",
                    hasLike = false,
                    publishDate = "2024-03-12"
                )
            ),
            onFavoriteClick = {},
        )
    }
}