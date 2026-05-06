package com.sssh.myremotes.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private lateinit var binding: FragmentSettingsBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentSettingsBinding.inflate(inflater, container, false)
        binding.apply {
            bSave.setOnClickListener(onClickListener())
        }
        return binding.root
    }
    companion object {
        @JvmStatic
        fun newInstance() = SettingsFragment()
    }

//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//        //pref = getSharedPreferences("MyPref", AppCompatActivity.MODE_PRIVATE)
//    }

//    private fun getSharedPreferences(s: String, modePrivate: Int) {
//      //  pref = getSharedPreferences("MyPref", AppCompatActivity.MODE_PRIVATE)
//    }

    private fun onClickListener():View.OnClickListener{
        return View.OnClickListener {
            when (it.id){
                R.id.bSave -> {

                }
            }
        }
    }


}