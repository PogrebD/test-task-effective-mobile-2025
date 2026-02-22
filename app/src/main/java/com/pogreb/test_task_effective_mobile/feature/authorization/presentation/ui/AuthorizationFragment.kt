package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.pogreb.test_task_effective_mobile.databinding.FragmentAuthorizationBinding
import com.pogreb.test_task_effective_mobile.feature.authorization.di.AuthorizationComponentProvider
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.AuthorizationRouter
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.event.AuthorizationEvent
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.ui.compose.AuthorizationScreen
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel.AuthorizationViewModel
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel.AuthorizationViewModelFactory
import com.pogreb.test_task_effective_mobile.shared.theme.AppTheme
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.getValue
import androidx.core.net.toUri

class AuthorizationFragment : Fragment() {
    companion object {
        fun newInstance(): AuthorizationFragment {
            return AuthorizationFragment()
        }
    }

    @Inject
    lateinit var factory: AuthorizationViewModelFactory

    @Inject
    lateinit var router: AuthorizationRouter

    private lateinit var binding: FragmentAuthorizationBinding

    private val viewModel: AuthorizationViewModel by viewModels {
        factory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val provider = requireActivity() as AuthorizationComponentProvider

        val authorizationComponent = provider.provideAuthorizationComponent()
        authorizationComponent.inject(this)

        setupEventListener()

        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAuthorizationBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(
        view: View, savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.authorizationComposeView.apply {
            setContent {
                AppTheme {
                    AuthorizationScreen(
                        viewModel = viewModel,
                        onLoginClick = { router.openCourses(parentFragmentManager) },
                    )
                }
            }
        }
    }

    fun setupEventListener() {

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.event.collect { event ->
                    when (event) {
                        is AuthorizationEvent.OpenLink -> {
                            val intent = Intent(Intent.ACTION_VIEW, event.url.toUri())
                            startActivity(intent)
                        }
                    }
                }
            }
        }
    }
}