package com.example.appuidesign1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.appuidesign1.databinding.ShrLoginFragmentBinding

class LoginFragment : Fragment() {

    private var _binding: ShrLoginFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ShrLoginFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up the buttons
        binding.nextButton.setOnClickListener {
            if (!isPasswordValid(binding.passwordTextInput.editText?.text)) {
                binding.passwordTextInput.error = getString(R.string.error_password_too_short)
            } else {
                binding.passwordTextInput.error = null
                (activity as MainActivity).supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.container, ProductGridFragment())
                    .commit()
            }
        }

        binding.cancelButton.setOnClickListener {
            binding.usernameTextInput.editText?.text?.clear()
            binding.passwordTextInput.editText?.text?.clear()
            binding.passwordTextInput.error = null
        }
    }

    private fun isPasswordValid(text: CharSequence?): Boolean {
        return text != null && text.length >= 8
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
