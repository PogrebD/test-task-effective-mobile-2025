package com.pogreb.courses.presentation.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pogreb.courses.domain.entity.Course
import com.pogreb.design.R
import com.pogreb.design.component.CourseCard
import com.pogreb.design.theme.AppTheme
import com.pogreb.design.theme.button
import com.pogreb.design.theme.buttonSmall

private val LightGray = Color(0xFF32333A)

@Composable
internal fun CoursesContent(
    modifier: Modifier = Modifier,
    searchQuery: String,
    courses: List<Course>,
    onSearchQueryChange: (String) -> Unit,
    onFavoriteClick: (Long) -> Unit,
    onSortClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            SearchTextField(
                text = searchQuery,
                modifier = Modifier
                    .weight(1f),
                hint = stringResource(R.string.hint_search_courses),
                onValueChange = onSearchQueryChange,
            )

            FilterButton()
        }

        SortTextButton(onSortClick)

        CoursesList(
            modifier = Modifier
                .weight(1f),
            courses = courses,
            onFavoriteClick = onFavoriteClick,
        )
    }
}

@Composable
private fun SearchTextField(
    text: String,
    modifier: Modifier,
    hint: String,
    onValueChange: (String) -> Unit,
) {
    TextField(
        value = text,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = {
            Text(
                text = hint,
                style = MaterialTheme.typography.button,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
            )
        },
        prefix = {
            Icon(
                painter = painterResource(R.drawable.search),
                contentDescription = stringResource(R.string.content_description_search),
                modifier = Modifier
                    .padding(end = 16.dp),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done,
        ),
        shape = ShapeDefaults.ExtraLarge,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            unfocusedContainerColor = LightGray,
        )
    )
}

@Composable
private fun FilterButton() {
    IconButton(
        onClick = { },
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = CircleShape,
            )
            .padding(horizontal = 4.dp, vertical = 4.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.funnel),
            contentDescription = stringResource(R.string.content_description_filter),
            tint = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun SortTextButton(onSortClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.End,
    ) {
        TextButton(
            onClick = onSortClick,
        ) {
            Text(
                text = stringResource(R.string.label_sort),
                style = MaterialTheme.typography.buttonSmall,
            )

            Icon(
                painter = painterResource(R.drawable.arrow_down_up),
                contentDescription = stringResource(R.string.content_description_sort),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun CoursesList(
    modifier: Modifier = Modifier,
    courses: List<Course>,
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
private fun PreviewCoursesContent() {
    AppTheme() {
        CoursesContent(
            modifier = Modifier,
            courses = listOf(
                Course(
                    id = 100,
                    title = "Java-разработчик с нуля",
                    text = "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
                    price = "999",
                    rate = "4.9",
                    startDate = "2024-05-22",
                    hasLike = false,
                    publishDate = "2024-02-02"
                ),
                Course(
                    id = 101,
                    title = "3D-дженералист",
                    text = "Освой профессию 3D-дженералиста и стань универсальным специалистом, который умеет создавать 3D-модели, текстуры и анимации, а также может строить карьеру в геймдеве, кино, рекламе или дизайне.",
                    price = "12000",
                    rate = "3.9",
                    startDate = "2024-09-10",
                    hasLike = false,
                    publishDate = "2024-01-20"
                ),
                Course(
                    id = 102,
                    title = "Python Advanced. Для продвинутых",
                    text = "Вы узнаете, как разрабатывать гибкие и высокопроизводительные серверные приложения на языке Kotlin. Преподаватели на вебинарах покажут пример того, как разрабатывается проект маркетплейса: от идеи и постановки задачи – до конечного решения",
                    price = "1299",
                    rate = "4.3",
                    startDate = "2024-10-12",
                    hasLike = true,
                    publishDate = "2024-08-10"
                ),
                Course(
                    id = 103,
                    title = "Системный аналитик",
                    text = "Освоите навыки системной аналитики с нуля за 9 месяцев. Будет очень много практики на реальных проектах, чтобы вы могли сразу стартовать в IT.",
                    price = "1199",
                    rate = "4.5",
                    startDate = "2024-04-15",
                    hasLike = false,
                    publishDate = "2024-01-13"
                ),
                Course(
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
            searchQuery = "",
            onSearchQueryChange = {},
            onSortClick = {},
        )
    }
}