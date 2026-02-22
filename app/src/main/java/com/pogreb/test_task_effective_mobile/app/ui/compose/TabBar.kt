package com.pogreb.test_task_effective_mobile.app.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pogreb.design.R
import com.pogreb.design.theme.AppTheme

@Composable
internal fun TabBar(
    activeTab: ActiveTab,
    activeTabBar: Boolean,
    onCoursesPageClick: () -> Unit,
    onFavoritePageClick: () -> Unit,
    onProfilePageClick: () -> Unit,
) {
    if (activeTabBar) {
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )

        Row(
            modifier = Modifier
                .padding(top = 1.dp)
                .background(
                    color = MaterialTheme.colorScheme.surface,
                )
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PageNavigationElement(
                onElementClick = onCoursesPageClick,
                color = getElementColor(activeTab, ActiveTab.COURSES),
                text = stringResource(R.string.label_main),
                contentDescriptor = stringResource(R.string.content_description_main_page_navigation),
                icon = painterResource(R.drawable.home_menu_element),
            )

            PageNavigationElement(
                onElementClick = onFavoritePageClick,
                color = getElementColor(activeTab, ActiveTab.FAVORITE),
                text = stringResource(R.string.label_favorite),
                contentDescriptor = stringResource(R.string.content_description_favorite_page_navigation),
                icon = painterResource(R.drawable.bookmark_menu_element),
            )

            PageNavigationElement(
                onElementClick = onProfilePageClick,
                color = getElementColor(activeTab, ActiveTab.PROFILE),
                text = stringResource(R.string.label_profile),
                contentDescriptor = stringResource(R.string.content_description_profile_page_navigation),
                icon = painterResource(R.drawable.profile_menu_element),
            )
        }
    }
}


@Composable
private fun PageNavigationElement(
    onElementClick: () -> Unit,
    color: Color,
    text: String,
    contentDescriptor: String,
    icon: Painter,
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .clickable(
                onClick = onElementClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescriptor,
            tint = color,
        )

        Text(
            text = text,
            color = color,
        )
    }
}

@Composable
private fun getElementColor(
    activeTab: ActiveTab,
    type: ActiveTab,
): Color =
    if (activeTab == type)
        MaterialTheme.colorScheme.primary
    else
        MaterialTheme.colorScheme.onSurface

internal enum class ActiveTab {
    COURSES, FAVORITE, PROFILE
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFF151515
)
@Composable
private fun PreviewTabBar() {
    AppTheme {
        TabBar(
            activeTab = ActiveTab.PROFILE,
            activeTabBar = true,
            onCoursesPageClick = {},
            onFavoritePageClick = {},
            onProfilePageClick = {},
        )
    }
}