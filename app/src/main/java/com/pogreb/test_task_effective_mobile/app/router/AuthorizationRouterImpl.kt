package com.pogreb.test_task_effective_mobile.app.router

import androidx.fragment.app.FragmentManager
import com.pogreb.authorization.presentation.AuthorizationRouter
import com.pogreb.courses.presentation.ui.CoursesFragment
import com.pogreb.design.R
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