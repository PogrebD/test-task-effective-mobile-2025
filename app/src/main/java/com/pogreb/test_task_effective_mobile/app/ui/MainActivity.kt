package com.pogreb.test_task_effective_mobile.app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.mutableStateOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.pogreb.authorization.di.AuthorizationComponent
import com.pogreb.authorization.presentation.ui.AuthorizationFragment
import com.pogreb.courses.di.CoursesComponent
import com.pogreb.courses.presentation.ui.CoursesFragment
import com.pogreb.design.R
import com.pogreb.design.databinding.ActivityMainBinding
import com.pogreb.test_task_effective_mobile.app.appComponent
import com.pogreb.test_task_effective_mobile.app.di.ComponentProvider
import com.pogreb.test_task_effective_mobile.app.ui.compose.ActiveTab
import com.pogreb.test_task_effective_mobile.app.ui.compose.TabBar
import com.pogreb.design.theme.AppTheme
import com.pogreb.favorite.di.FavoriteComponent
import com.pogreb.favorite.presentation.ui.FavoriteFragment
import com.pogreb.profile.di.ProfileComponent
import com.pogreb.profile.ui.ProfileFragment

class MainActivity : AppCompatActivity(),
    ComponentProvider {
    private lateinit var binding: ActivityMainBinding
    private var currentScreen = mutableStateOf(ActiveTab.COURSES)
    var availableTabBar = mutableStateOf(false)

    private val backStackListener = FragmentManager.OnBackStackChangedListener {
        updateBottomBar()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomBar()

        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .add(R.id.fragment_container_view, AuthorizationFragment.Companion.newInstance())
                .addToBackStack(null)
                .commit()
        }

        setupFragmentListener()
    }

    override fun onDestroy() {
        super.onDestroy()
        supportFragmentManager.removeOnBackStackChangedListener(backStackListener)
    }

    private fun setupBottomBar() {
        binding.bottomBarComposeView.setContent {
            AppTheme {
                TabBar(
                    activeTab = currentScreen.value,
                    activeTabBar = availableTabBar.value,
                    onCoursesPageClick = {
                        openPage(
                            CoursesFragment.newInstance(),
                            ActiveTab.COURSES
                        )
                    },
                    onFavoritePageClick = {
                        openPage(
                            FavoriteFragment.newInstance(),
                            ActiveTab.FAVORITE
                        )
                    },
                    onProfilePageClick = {
                        openPage(
                            ProfileFragment.newInstance(),
                            ActiveTab.PROFILE
                        )
                    },
                )
            }
        }
    }

    private fun setupFragmentListener() {
        supportFragmentManager.addOnBackStackChangedListener(backStackListener)
    }

    private fun updateBottomBar() {
        val currentFragment = supportFragmentManager
            .findFragmentById(binding.fragmentContainerView.id)

        availableTabBar.value = when (currentFragment) {
            is AuthorizationFragment -> false
            else -> true
        }
    }

    private fun openPage(fragment: Fragment, activeTab: ActiveTab) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container_view, fragment)
            .commit()

        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)

        currentScreen.value = activeTab
    }

    override fun provideAuthorizationComponent(): AuthorizationComponent =
        appComponent.authorizationComponent()

    override fun provideCoursesComponent(): CoursesComponent =
        appComponent.coursesComponent()

    override fun provideProfileComponent(): ProfileComponent =
        appComponent.profileComponent()

    override fun provideFavoriteComponent(): FavoriteComponent =
        appComponent.favoriteComponent()
}