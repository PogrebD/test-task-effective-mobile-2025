package com.pogreb.design.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pogreb.design.R
import com.pogreb.design.theme.AppTheme
import com.pogreb.design.theme.buttonSmall
import com.pogreb.design.theme.caption

private val glass = Color(0x7A333A4D)

@Composable
fun CourseCard(
    rate: String,
    hasLike: Boolean,
    publishDate: String,
    title: String,
    text: String,
    price: String,
    onFavoriteClick: () -> Unit,
    onDetailClick: () -> Unit = {},
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = ShapeDefaults.Large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    ) {
        Column {
            ImageSection(
                hasLike = hasLike,
                publishDate = publishDate,
                rate = rate,
                onFavoriteClick = onFavoriteClick,
            )

            CourseInfoSection(
                title = title,
                text = text,
                price = price,
                onDetailClick = onDetailClick,
            )
        }
    }
}

@Composable
private fun ImageSection(
    modifier: Modifier = Modifier,
    hasLike: Boolean,
    publishDate: String,
    rate: String,
    onFavoriteClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(114.dp),
    ) {
        Image(
            painter = painterResource(R.drawable.course_image),
            contentDescription = stringResource(R.string.content_description_course_description),
            modifier = Modifier
                .fillMaxSize()
                .clip(ShapeDefaults.Medium),
            contentScale = ContentScale.Crop,
        )

        FavoriteButton(
            modifier = Modifier
                .align(Alignment.TopEnd),
            hasLike = hasLike,
            onFavoriteClick = onFavoriteClick,
        )

        Row(
            modifier = Modifier
                .align(Alignment.BottomStart),
        ) {
            RateText(rate)

            Text(
                text = publishDate,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .background(
                        color = glass,
                        shape = ShapeDefaults.Medium,
                    )
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.caption,
            )
        }
    }
}

@Composable
private fun RateText(
    rate: String,
) {
    Row(
        modifier = Modifier
            .padding(start = 8.dp, bottom = 8.dp, end = 4.dp)
            .background(
                color = glass,
                shape = ShapeDefaults.Medium,
            )
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.star),
            contentDescription = stringResource(R.string.content_description_rate),
            tint = MaterialTheme.colorScheme.primary,
        )

        Text(
            text = rate,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.caption,
        )
    }
}

@Composable
private fun FavoriteButton(
    modifier: Modifier = Modifier,
    hasLike: Boolean,
    onFavoriteClick: () -> Unit,
) {
    IconButton(
        onClick = onFavoriteClick,
        modifier = modifier,
    ) {
        Icon(
            painter = painterResource(getBookmarkType(hasLike)),
            contentDescription = stringResource(R.string.content_description_insert_favorite),
            modifier = Modifier
                .background(
                    color = glass,
                    shape = CircleShape,
                )
                .padding(horizontal = 8.dp, vertical = 6.dp),
            tint = getBookmarkColor(hasLike),
        )
    }
}

private fun getBookmarkType(hasLike: Boolean): Int =
    if (hasLike) R.drawable.bookmark_green
    else R.drawable.bookmark

@Composable
private fun getBookmarkColor(hasLike: Boolean): Color =
    if (hasLike) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.onSurface

@Composable
private fun CourseInfoSection(
    modifier: Modifier = Modifier,
    title: String,
    text: String,
    price: String,
    onDetailClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp),
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 12.dp),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleMedium,
        )

        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurface,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2,
            style = MaterialTheme.typography.bodySmall,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.pattern_amount, price),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium,
            )

            MoreDetailsButton(onDetailClick)
        }
    }
}

@Composable
private fun MoreDetailsButton(
    onDetailClick: () -> Unit,
) {
    TextButton(
        onClick = onDetailClick
    ) {
        Text(
            text = stringResource(R.string.label_more_details),
            style = MaterialTheme.typography.buttonSmall,
        )

        Icon(
            painter = painterResource(R.drawable.arrow_right_short_fill),
            contentDescription = stringResource(R.string.content_description_more_details),
            tint = MaterialTheme.colorScheme.primary,
        )
    }
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFF151515
)
@Composable
private fun PreviewCourseCard() {
    AppTheme {
        CourseCard(
            rate = "4.9",
            hasLike = false,
            publishDate = "22 Мая 2024",
            title = "Java-разработчик с нуля",
            text = "Освойте backend-разработку \nи программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
            price = "999",
            onFavoriteClick = {},
            onDetailClick = {},
        )
    }
}
