package com.sssh.myremotes.fragments

//POWER = 110110 000001
//SPEED = 110110 000010
//MODE  = 110110 000100
//TIMER = 110110 001000
//OSC   = 110110 010000


import android.annotation.SuppressLint
import android.os.*
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.FragmentNeolineBinding
import com.sssh.myremotes.ir.ConsumerIrManager
import java.util.Timer

class FragmentNeoline : Fragment() {
    private lateinit var binding: FragmentNeolineBinding
    //private val timeRC5 = 200L
    private var timer = Timer()
    //private var kod = 0L
    private lateinit var manager: ConsumerIrManager

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments = Bundle().apply {
        }
        binding = FragmentNeolineBinding.inflate(
            inflater,
            container,
            false
        )
        binding.apply {
            neoPowerBtn.setOnClickListener(onClickListener())
            neoSpeedBtn.setOnClickListener(onClickListener())
            neoOscBtn.setOnClickListener(onClickListener())
            neoModeBtn.setOnClickListener(onClickListener())
            neoTimerBtn.setOnClickListener(onClickListener())
        }
        return binding.root
    }

    companion object {
        @JvmStatic
        fun newInstance() =
            FragmentNeoline().apply {
                arguments = Bundle().apply {
                }
            }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener {
            when (it.id) {
                R.id.neoPowerBtn -> sendNeo("110110000001", true) // 3457
                R.id.neoSpeedBtn -> sendNeo("110110000010", true) // 3458
                R.id.neoModeBtn -> sendNeo("110110000100", true) // 3460
                R.id.neoTimerBtn -> sendNeo("110110001000", true) // 3464
                R.id.neoOscBtn -> sendNeo("110110010000", true) // 3472
            }
        }
    }

    private fun sendNeo(code: String, v: Boolean) {
        activity?.let {
            (it as MainActivity).sendNeoMain(code, v)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        timer.cancel()
    }

    override fun onStop() {
        super.onStop()
        timer.cancel()
    }

    override fun onPause() {
        super.onPause()
        timer.cancel()
    }
}