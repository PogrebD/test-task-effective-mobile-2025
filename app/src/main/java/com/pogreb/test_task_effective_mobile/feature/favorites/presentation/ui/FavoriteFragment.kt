package com.pogreb.test_task_effective_mobile.feature.favorites.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.pogreb.test_task_effective_mobile.databinding.FragmentCoursesBinding
import com.pogreb.test_task_effective_mobile.databinding.FragmentFavoriteBinding
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponentProvider
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui.CoursesFragment
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui.compose.CoursesScreen
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel.CoursesViewModel
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel.CoursesViewModelFactory
import com.pogreb.test_task_effective_mobile.feature.favorites.di.FavoriteComponentProvider
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.ui.compose.FavoriteScreen
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.viewmodel.FavoriteViewModel
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.viewmodel.FavoriteViewModelFactory
import com.pogreb.test_task_effective_mobile.shared.theme.AppTheme
import javax.inject.Inject
import kotlin.getValue

class FavoriteFragment : Fragment() {
    companion object {
        fun newInstance(): FavoriteFragment {
            return FavoriteFragment()
        }
    }

    @Inject
    lateinit var factory: FavoriteViewModelFactory

    private lateinit var binding: FragmentFavoriteBinding

    private val viewModel: FavoriteViewModel by viewModels {
        factory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val provider = requireActivity() as FavoriteComponentProvider

        val favoriteComponent = provider.provideFavoriteComponent()
        favoriteComponent.inject(this)

        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentFavoriteBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(
        view: View, savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.favoriteComposeView.apply {
            setContent {
                AppTheme {
                    FavoriteScreen(
                        viewModel = viewModel,
                    )
                }
            }
        }
    }
}