package com.sssh.myremotes.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.Fragment6Binding
class Fragment6 : Fragment() {
    private lateinit var binding: Fragment6Binding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        arguments?.let {
            //      ip = it.getString(ARG_PARAM1)
        }
        binding = Fragment6Binding.inflate(inflater, container, false)
        binding.apply {
            pwrBtBtn.setOnClickListener(onClickListener())
            stopBtBtn.setOnClickListener(onClickListener())
            muteBtBtn.setOnClickListener(onClickListener())
            modeBtBtn.setOnClickListener(onClickListener())
            backBtBtn.setOnClickListener(onClickListener())
            eqBtBtn.setOnClickListener(onClickListener())
            leftBtBtn.setOnClickListener(onClickListener())
            rightBtBtn.setOnClickListener(onClickListener())
            playBtBtn.setOnClickListener(onClickListener())
            volDownBtBtn.setOnClickListener(onClickListener())
            volUpBtBtn.setOnClickListener(onClickListener())
            b0BtBtn.setOnClickListener(onClickListener())
            b1BtBtn.setOnClickListener(onClickListener())
            b2BtBtn.setOnClickListener(onClickListener())
            b3BtBtn.setOnClickListener(onClickListener())
            b4BtBtn.setOnClickListener(onClickListener())
            b5BtBtn.setOnClickListener(onClickListener())
            b6BtBtn.setOnClickListener(onClickListener())
            b7BtBtn.setOnClickListener(onClickListener())
            b8BtBtn.setOnClickListener(onClickListener())
            b9BtBtn.setOnClickListener(onClickListener())
        }
        return binding.root
    }
    companion object {
        @JvmStatic
        fun newInstance() = Fragment6().apply {
            arguments = Bundle().apply {
                //putString(ARG_PARAM1, param1)
            }
        }
    }
    private fun onClickListener():View.OnClickListener{
        return View.OnClickListener {
            when (it.id){
                R.id.pwrBtBtn -> sendNec(0xFFA25D)
                R.id.stopBtBtn -> sendNec(0xFF629D)
                R.id.muteBtBtn -> sendNec(0xFFE21D)
                R.id.modeBtBtn -> sendNec(0xFF22DD)
                R.id.backBtBtn -> sendNec(0xFF02FD)
                R.id.eqBtBtn -> sendNec(0xFFC23D)
                R.id.leftBtBtn -> sendNec(0xFFE01F)
                R.id.rightBtBtn -> sendNec(0xFFA857)
                R.id.playBtBtn -> sendNec(0xFF906F)
                R.id.volDownBtBtn -> sendNec(0xFF6897)
                R.id.volUpBtBtn -> sendNec(0xFF9867)
                R.id.b0BtBtn -> sendNec(0xFFB04F)
                R.id.b1BtBtn -> sendNec(0xFF30CF)
                R.id.b2BtBtn -> sendNec(0xFF18E7)
                R.id.b3BtBtn -> sendNec(0xFF7A85)
                R.id.b4BtBtn -> sendNec(0xFF10EF)
                R.id.b5BtBtn -> sendNec(0xFF38C7)
                R.id.b6BtBtn -> sendNec(0xFF5AA5)
                R.id.b7BtBtn -> sendNec(0xFF42BD)
                R.id.b8BtBtn -> sendNec(0xFF4AB5)
                R.id.b9BtBtn -> sendNec(0xFF52AD)
            }
        }
    }

    private fun sendNec(code: Long) {
        activity?.let {
            (it as MainActivity).sendNecMain(code,true)
        }
    }

}

