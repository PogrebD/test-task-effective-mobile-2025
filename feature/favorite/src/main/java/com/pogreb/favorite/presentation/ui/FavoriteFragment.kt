package com.pogreb.favorite.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.pogreb.design.databinding.FragmentFavoriteBinding
import com.pogreb.design.theme.AppTheme
import com.pogreb.favorite.di.FavoriteComponentProvider
import com.pogreb.favorite.presentation.ui.compose.FavoriteScreen
import com.pogreb.favorite.presentation.viewmodel.FavoriteViewModel
import com.pogreb.favorite.presentation.viewmodel.FavoriteViewModelFactory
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