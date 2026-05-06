package com.sssh.myremotes.fragments
//
//import android.os.Bundle
//import androidx.fragment.app.Fragment
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import com.sssh.myremotes.R
//
//// TODO: Rename parameter arguments, choose names that match
//// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
//private const val ARG_PARAM1 = "param1"
//private const val ARG_PARAM2 = "param2"
//
///**
// * A simple [Fragment] subclass.
// * Use the [SmartFragment.newInstance] factory method to
// * create an instance of this fragment.
// */
//class SmartFragment : Fragment() {
//    // TODO: Rename and change types of parameters
//    private var param1: String? = null
//    private var param2: String? = null
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        arguments?.let {
//            param1 = it.getString(ARG_PARAM1)
//            param2 = it.getString(ARG_PARAM2)
//        }
//    }
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        // Inflate the layout for this fragment
//        return inflater.inflate(R.layout.fragment_smart, container, false)
//    }
//
//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment SmartFragment.
//         */
//        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            SmartFragment().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
//                }
//            }
//    }
//}


//package com.sssh.myremotes.fragments
//package com.sssh.myremotes.fragments


import android.annotation.SuppressLint
import android.os.*
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.FragmentSmartBinding
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.TimeUnit
class SmartFragment : Fragment() {
    private lateinit var binding: FragmentSmartBinding
    private val timeRC5 = 200L
    private var timer = Timer()

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments = Bundle().apply {
        }
        binding = FragmentSmartBinding.inflate(inflater, container, false)
        binding.apply {
            combiPwrBtn.setOnClickListener(onClickListener())
            combiMuteBtn.setOnClickListener(onClickListener())
            combiOkBtn.setOnClickListener(onClickListener())
            combiBackBtn.setOnClickListener(onClickListener())
            yuotube.setOnClickListener(onClickListener())
            tvOnOff.setOnClickListener(onClickListener())
            a95OnOff.setOnClickListener(onClickListener())

            //combiUpBtn.setOnClickListener(onClickListener())
            //combiDownBtn.setOnClickListener(onClickListener())
            //combiLeftBtn.setOnClickListener(onClickListener())
            //combiRightBtn.setOnClickListener(onClickListener())

            combiUpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Up")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            combiDownBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Down")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            combiLeftBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Left")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            combiRightBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Right")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            a95VolDown.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95VolDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            a95VolUp.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95VolUp")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            tvVolDown.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("tvDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            tvVolUp.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("tvUp")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
        }
        return binding.root
    }

    private fun timerStart(s:String) {
        timer.schedule(object : TimerTask() {
            override fun run() {
                if (s == "a95Up"){sendNec(0xFB58A7, false)}
                if (s == "a95Down"){sendNec(0xFB12ED, false)}
                if (s == "a95Left"){sendNec(0xFBE21D, false)}
                if (s == "a95Right"){sendNec(0xFBE01F, false)}
                if (s == "a95VolUp"){sendNec(0xFBBA45, true)}
                if (s == "a95VolDown"){sendNec(0xFB3AC5, true)}
                if (s == "tvUp"){sendNec(0x20DF40BF, true)}
                if (s == "tvDown"){sendNec(0x20DFC03F, true)}
            }
        }, 0, 170)
    }

    companion object {
        @JvmStatic
        fun newInstance() =
            SmartFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener {
            when (it.id) {
                R.id.combiPwrBtn -> combiPower()
                R.id.combiMuteBtn -> sendNec(0x20DF906F, true)
                R.id.combiOkBtn -> sendNec(0xFB609F, true)
                R.id.combiBackBtn -> sendNec(0xFB50AF, true)
                R.id.yuotube -> sendNec(0xFBD22D, true)
                R.id.tvOnOff -> sendNec(0x20DF10EF, true)
                R.id.a95_OnOff -> sendNec(0xFB38C7, true)
            }
        }
    }

    private fun combiPower() {
        sendNec(0x20DF10EF, true)
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        sendNec(0xFB38C7, true)
    }

    private fun sendNec(code: Long, v:Boolean) {
        activity?.let {
            (it as MainActivity).sendNecMain(code, v)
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