package com.pogreb.courses.presentation.ui

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.pogreb.courses.di.CoursesComponentProvider
import com.pogreb.courses.presentation.ui.compose.CoursesScreen
import com.pogreb.courses.presentation.viewmodel.CoursesViewModel
import com.pogreb.courses.presentation.viewmodel.CoursesViewModelFactory
import com.pogreb.design.databinding.FragmentCoursesBinding
import com.pogreb.design.theme.AppTheme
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

    @RequiresApi(Build.VERSION_CODES.O)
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