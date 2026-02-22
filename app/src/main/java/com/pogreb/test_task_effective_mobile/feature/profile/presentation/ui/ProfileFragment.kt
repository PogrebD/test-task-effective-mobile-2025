package com.pogreb.test_task_effective_mobile.feature.profile.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.pogreb.test_task_effective_mobile.databinding.FragmentProfileBinding
import com.pogreb.test_task_effective_mobile.feature.profile.di.ProfileComponentProvider
import com.pogreb.test_task_effective_mobile.feature.profile.presentation.ui.compose.ProfileScreen
import com.pogreb.test_task_effective_mobile.shared.theme.AppTheme

class ProfileFragment : Fragment() {
    companion object {
        fun newInstance(): ProfileFragment {
            return ProfileFragment()
        }
    }

    private lateinit var binding: FragmentProfileBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        val provider = requireActivity() as ProfileComponentProvider

        val profileComponent = provider.provideProfileComponent()
        profileComponent.inject(this)

        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(
        view: View, savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.profileComposeView.apply {
            setContent {
                AppTheme {
                    ProfileScreen()
                }
            }
        }
    }
}