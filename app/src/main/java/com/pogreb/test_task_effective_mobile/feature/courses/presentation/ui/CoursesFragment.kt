package com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.pogreb.test_task_effective_mobile.databinding.FragmentCoursesBinding
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponentProvider
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui.compose.CoursesScreen
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel.CoursesViewModel
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel.CoursesViewModelFactory
import com.pogreb.test_task_effective_mobile.shared.theme.AppTheme
import javax.inject.Inject

class CoursesFragment : Fragment() {
    companion object {
        fun newInstance(): CoursesFragment {
            return CoursesFragment()
        }
    }

    @Inject
    lateinit var factory: CoursesViewModelFactory

    private lateinit var binding: FragmentCoursesBinding

    private val viewModel: CoursesViewModel by viewModels {
        factory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val provider = requireActivity() as CoursesComponentProvider

        val coursesComponent = provider.provideCoursesComponent()
        coursesComponent.inject(this)

        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentCoursesBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(
        view: View, savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.coursesComposeView.apply {
            setContent {
                AppTheme {
                    CoursesScreen(
                        viewModel = viewModel,
                    )
                }
            }
        }
    }
}