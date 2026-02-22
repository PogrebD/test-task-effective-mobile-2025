package com.pogreb.test_task_effective_mobile.app.router

import androidx.fragment.app.FragmentManager
import com.pogreb.test_task_effective_mobile.R
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.AuthorizationRouter
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui.CoursesFragment
import javax.inject.Inject

class AuthorizationRouterImpl @Inject constructor() : AuthorizationRouter {
    override fun openCourses(fragmentManager: FragmentManager) {
        fragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container_view, CoursesFragment.newInstance())
            .addToBackStack(null)
            .commit()
    }
}