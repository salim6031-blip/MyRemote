package com.sssh.myremotes.fragments

import android.annotation.SuppressLint
import android.os.*
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.squareup.picasso.Picasso
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.FragmentCombiBinding
import java.io.IOException
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.TimeUnit
import android.os.Bundle
import android.widget.Toast
import java.io.*

private const val ARG_PARAM1 = "scanTime"
private const val ARG_PARAM2 = "scanPeriod"
private const val ARG_PARAM3 = "stepCount"

class FragmentCombi : Fragment() {
    private lateinit var binding: FragmentCombiBinding
    private val timeMill = 50L
    private val timeRC5 = 200L
    private var timer = Timer()
    private var scanTime: String? = null
    private var scanPeriod: String? = null
    private var stepCount: String? = null
    private var newChList = mutableListOf(
        "186,Current Time,currenttime.png",
        "2,Известия,iz.png",
        "3,Первый канал HD,pervij.png",
        "35,РЕН,ren.png",
        "5,Россия 24,ros24.png",
        "11,Москва 24,m24.png",
        "12,РБК,rbk.png",
        "10,Мир 24,mir24.png",
        "98,360 Подмосковье,360news.png",
        "161,НСТВ,nstv.png",
        "162,ТВ Центр Москва,tvc.png",
        "8,ТВ-3,tv3.png",
        "34,Мир сериала,mir_seriala.png",
        "164,Мир 24,mir24.png",
        "17,ОТВ Екат,otv.png",
        "18,TV XXI,xxl.png",
        "19,Т24,t24.png",
        "220,Кино ТВ +4,kinotv.png",
        "155,Кино ТВ HD,kinotv.png",
        "21,МУЖСКОЕ КИНО HD,mujskoe_kino.png",
//        "22,КИНОМИКС HD,kinomix.png",
//        "33,КИНОСЕМЬЯ HD,kinosemia.png",
//        "127,Наше новое кино,nashe_kino.png",
//        "88,Индийское кино,indi_kino.png",
//        "23,TV 1000 Action,tv1000act.png",
//        "24,TV 1000,tv1000.png",
//        "36,TV 1000 Русское кино,tv1000.png",
//        "25,VIP Premiere,vipremiere.png",
//        "26,VIP Megahit,vipegahit.png",
//        "157,VIP Serial HD,vip_serial.png",
//        "40,VIP Comedy,vipomedy.png",
//        "27,Синема HD,cinema.png",
//        "65,Синема,cinema.png",
//        "39,Еврокино,erokino.png",
//        "28,Иллюзион+,illuzion.png",
//        "38,Русский иллюзион,rus_ill.png",
//        "29,SHOT TV,shot_tv.png",
//        "30,Аmedia 1,a1.png",
//        "32,Amedia 2,a2.png",
//        "67,Amedia 2,a2.png",
//        "31,Amedia Premium HD,amedia_premium_hd.png",
//        "41,Amedia Hit HD,amedia_hit.png",
//        "42,Disney,disney.png",
//        "43,8 канал,ch8k.png",
//        "102,Мужской,mujskoj.png",
//        "46,ТНТ Music,tnt_music.png",
//        "133,ТНТ HD,tnt_hd.png",
//        "119,ТНТ,tnt.png",
//        "160,TNT4 +7,tnt6.png",
//        "93,ТНТ 4,tnt_4.png",
//        "47,СТС Love,sts_love.png",
//        "105,СТС +2,sts.png",
//        "118,СТС,sts.png",
//        "142,СТС Kids,sts_kids.png",
//        "49,.Red,red.png",
//    "50,.Sci-Fi,scifi.png",
//    "251,.Black,black.png",
//    "56,Домашний,domash.png",
//    "59,Наука,nauka.png",
//    "60,Моя планета,myplaneta.png",
//    "78,ЗооПарк,zoo.png",
//    "89,Охота и рыбалка,ohota.png",
//    "110,Тайны галактики,galaxy.png",
//    "112,Океан,okean.png",
//    "45,Ю ТВ,you_tv.png",
//    "48,Матч Премьер,match_prem.png",
//    "116,Матч ТВ,match_tv.png",
//    "58,Матч Премьер!,match_prem.png",
//    "120,Da Vinci Learning,da_vinci_learn.png",
//    "121,Viasat Explorer,viasat_explore.png",
//    "122,Viasat History,viahistory.png",
//    "123,Viasat Nature,viasat_nature.png",
//    "156,Viasat Nature/History,viasat_hist_nat.png",
//    "124,Viasat Sport,viasat_sport.png",
//    "163,Татарстан Новый век,tnv.png",
//    "64,Туган Тел,tugantel.png",
//    "146,Живая природа,live_nature.png",
//    "137,Совершенно секретно,top_secret.png",
//    "85,Точка отрыва,tochka_otr.png",
//    "83,КВН ТВ,kvn.png",
//    "96,ЛОТ-Регион,lot.png",
//    "117,Карусель,karusel.png",
//    "61,Мульт,mult.png",
//    "97,Большая Азия,big_asia.png",
//    "86,Конный мир,konn_mir.png",
//    "101,RTG TV,rtg_tv.png",
//    "147,RTG HD,rtg_hd.png",
//    "74,RT Int,rtg_tv.png",
//    "75,RT DOC HD,rt_doc.png",
//    "91,Восток ТВ,vistok_tv.png",
//    "132,Plan B HD,planB.png",
//    "136,Extreme Sport,extreme_sport.png",
//    "138,Волга,volga.png",
//    "145,Глазами туриста,glaz_tur.png",
//    "95,Доктор,doctor.png",
//    "187,Любимое кино HB13,lovekino.png",
//    "166,EurasiaWorldWide,eurasia1.png",
//    "174,AlJazeeraEng,aljazeera1.png",
//    "165,AlJazeeraArab,aljazeera.png",
//    "1,BBC News,bbc_worlsnews.png",
//    "182,DW Eng,dw.png",
//    "84,НТВ Хит,ntv_hit.png",
//    "128,НТВ Стиль,ntv_stil.png",
//    "129,НТВ Право,ntv_pravo.png",
//    "37,НТВ сериал,ntv_serial.png",
//    "9,НТВ,ntv.png",
//    "15,НТВ HD,ntvhd.png",
//    "16,НТВ +2,ntv2.png",
//    "73,NTV Kazakstan,ntv6.png",
//    "13,Звезда,zvezda.png",
//    "14,Звезда +2,zvezda.png",
//    "4,Первый канал +,pervij.png",
//    "148,Первый канал +,pervij.png",
//    "151,Первый канал,pervij.png",
//    "152,Россия 24,ros24.png",
//    "6,Россия HD,ros_hd.png",
//    "7,Россия-1 +2,ross1.png",
//    "149,Россия-1,ross1.png",
//    "189,REN-2,ren2.png"
    )
    private var scanFlag = false
    private val necCode = listOf(
        0x80BF59A6,
        0x80BF718E,
        0x80BF619E,
        0x80BFF10E,
        0x80BF49B6,
        0x80BFE11E,
        0x80BFC936,
        0x80BF6996,
        0x80BF41BE,
        0x80BFE916
    )
    private val necCodeOk = 0x80BF5BA4
    private var frChNum = mutableListOf<String>()
    private var frChTitle = mutableListOf<String>()
    private var frChImage = mutableListOf<String>()
    private val filename = "chlist.csv"
    private var channelCount = 88
    private var scanChNum = 0
    private var countDownTimer1: CountDownTimer? = null

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments = Bundle().apply {
            scanTime = arguments?.getString(ARG_PARAM1)
            scanPeriod = arguments?.getString(ARG_PARAM2)
            stepCount = arguments?.getString(ARG_PARAM3)
        }
        getChannelLists(filename)
        binding = FragmentCombiBinding.inflate(inflater, container, false)
        binding.apply {
            lastBtn.setOnClickListener(onClickListener())
            combiPwrBtn.setOnClickListener(onClickListener())
            tvInput.setOnClickListener(onClickListener())
            combiMuteBtn.setOnClickListener(onClickListener())
            combiOkBtn.setOnClickListener(onClickListener())
            combiUpBtn.setOnClickListener(onClickListener())
            combiDownBtn.setOnClickListener(onClickListener())
            combiLeftBtn.setOnClickListener(onClickListener())
            combiRightBtn.setOnClickListener(onClickListener())
            combiInfoBtn.setOnClickListener(onClickListener())
            combiExitBtn.setOnClickListener(onClickListener())
            combiLeftBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("satLeft")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {
                        timer.cancel()
                    }
                    else -> {}
                }
                true
            }
            combiRightBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("satRight")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {
                        timer.cancel()
                    }
                    else -> {}
                }
                true
            }
            combiUpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("satUp")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {
                        timer.cancel()
                    }
                    else -> {}
                }
                true
            }
            combiDownBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("satDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {
                        timer.cancel()
                    }
                    else -> {}
                }
                true
            }
            scanBtn.setOnClickListener(onClickListener())
            recallBtn.setOnClickListener(onClickListener())
            numPadBtn.setOnClickListener(onClickListener())
            yuotube.setOnClickListener(onClickListener())
            yuotube.setOnLongClickListener(onLongClickListener())
            val buttonsList = listOf(
                row1.but1, row1.but2, row1.but3, row1.but4, row1.but5, row1.but6,
                row2.but1, row2.but2, row2.but3, row2.but4, row2.but5, row2.but6,
                row3.but1, row3.but2, row3.but3, row3.but4, row3.but5, row3.but6,
                row4.but1, row4.but2, row4.but3, row4.but4, row4.but5, row4.but6,
                row5.but1, row5.but2, row5.but3, row5.but4, row5.but5, row5.but6,
                row6.but1, row6.but2, row6.but3, row6.but4, row6.but5, row6.but6,
                row7.but1, row7.but2, row7.but3, row7.but4, row7.but5, row7.but6,
                row8.but1, row8.but2, row8.but3, row8.but4, row8.but5, row8.but6,
                row9.but1, row9.but2, row9.but3, row9.but4, row9.but5, row9.but6,
                row10.but1, row10.but2, row10.but3, row10.but4, row10.but5, row10.but6,
                row11.but1, row11.but2, row11.but3, row11.but4, row11.but5, row11.but6,
                row12.but1, row12.but2, row12.but3, row12.but4, row12.but5, row12.but6,
                row13.but1, row13.but2, row13.but3, row13.but4, row13.but5, row13.but6,
                row14.but1, row14.but2, row14.but3, row14.but4, row14.but5, row14.but6,
                row15.but1, row15.but2, row15.but3, row15.but4, row15.but5, row15.but6,
                row16.but1, row16.but2, row16.but3, row16.but4, row16.but5, row16.but6,
                row17.but1, row17.but2, row17.but3, row17.but4, row17.but5, row17.but6,
                row18.but1, row18.but2, row18.but3, row18.but4, row18.but5, row18.but6,
                row19.but1, row19.but2, row19.but3, row19.but4, row19.but5, row19.but6,
                row20.but1, row20.but2, row20.but3, row20.but4, row20.but5, row20.but6,
                row21.but1, row21.but2, row21.but3, row21.but4, row21.but5, row21.but6,
                row22.but1, row22.but2, row22.but3, row22.but4, row22.but5, row22.but6,
                row23.but1, row23.but2, row23.but3, row23.but4, row23.but5, row23.but6,
                row24.but1, row24.but2, row24.but3, row24.but4, row24.but5, row24.but6,
                row25.but1, row25.but2, row25.but3, row25.but4, row25.but5, row25.but6,
                row26.but1, row26.but2, row26.but3, row26.but4, row26.but5, row26.but6,
                row27.but1, row27.but2, row27.but3, row27.but4, row27.but5, row27.but6,
                row28.but1, row28.but2, row28.but3, row28.but4, row28.but5, row28.but6,
                row29.but1, row29.but2, row29.but3, row29.but4, row29.but5, row29.but6,
                row30.but1, row30.but2, row30.but3, row30.but4, row30.but5, row30.but6
            )
            for (i in 0..channelCount) {
                buttonsList[i].setOnClickListener(channelButtonListener())
                buttonsList[i].tag = i
                try {
                    Picasso.get()
                        .load("file:///android_asset/images/${frChImage[i]}")
                        .into(buttonsList[i])
                } catch (e: IOException) {
                    e.printStackTrace()
                }
                buttonsList[i].visibility = View.VISIBLE
            }
        }
        return binding.root
    }

    @SuppressLint("SetTextI18n")
    private fun channelButtonListener(): View.OnClickListener {
        return View.OnClickListener {
            val tag: Int = it.tag as Int
            for (c in 0..channelCount) {
                if (tag == c) {
                    sendNecSplit(frChNum[c])
                    binding.tvChannel.text = "${frChNum[c]} - ${frChTitle[c]}"
                }
            }
            scanChNum = frChNum[tag].toInt()
        }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener { it ->
            when (it.id) {
                R.id.lastBtn -> lastChannel()
                R.id.combiPwrBtn -> combiPower()
                R.id.tv_input -> sendRC5(0x38)
                R.id.combiMuteBtn -> sendNec(0x80BFD12E)
                R.id.combiOkBtn -> sendNec(0x80BF5BA4)
                R.id.combiInfoBtn -> sendNec(0x80BFB34C)
                R.id.combiExitBtn -> sendNec(0x80BFEB14)
                R.id.recallBtn -> sendNec(0x80BFC13E) //recall
                R.id.yuotube -> stepCount?.let { it1 ->
                    sendYoutube(
                        it1.toInt(),
                        0x30
                    )
                } //перекл на андроид бокс
                R.id.numPadBtn -> {
                    activity?.let {
                        (it as MainActivity).openMainNumPadDialog() // вызываем меню цифровых кнопок
                    }
                }
                R.id.scanBtn -> {
                    scanFlag = !scanFlag
                    if (scanFlag) binding.scanBtn.setImageResource(R.drawable.scan_run) else binding.scanBtn.setImageResource(
                        R.drawable.scan_stop
                    )
                    startScan(scanFlag, scanChNum)
                }
            }
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(scanTime: String, scanPeriod: String, stCount: String) =
            FragmentCombi().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, scanTime)
                    putString(ARG_PARAM2, scanPeriod)
                    putString(ARG_PARAM3, stCount)
                }
            }
    }

    private fun onLongClickListener(): View.OnLongClickListener {
        return View.OnLongClickListener { it ->
            when (it.id) {
                R.id.yuotube -> stepCount?.let { it1 ->
                    sendYoutube(
                        it1.toInt(),
                        0x2F
                    )
                } //перекл с андроидбокса на тюнер
            }
            return@OnLongClickListener true
        }
    }

    private fun combiPower() {
        activity?.let {
            (it as MainActivity).sendNecMain(0x80BF3BC4, true)
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        activity?.let {
            (it as MainActivity).sendRC5Main(0x37, false) // обманка RC5
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        activity?.let {
            (it as MainActivity).sendRC5Main(0xC, false)
        }
    }

    private fun sendNec(code: Long) {
        activity?.let {
            (it as MainActivity).sendNecMain(code, true)
        }
    }

    private fun sendNecSplit(channelNum: String) {
        val numArr = channelNum.split("")
        var vBool = true
        for (i in numArr.indices) {
            if (numArr[i].isNotEmpty()) {
                val num = numArr[i].toInt()
                activity?.let {
                    (it as MainActivity).sendNecMain(necCode[num], vBool)
                }
                TimeUnit.MILLISECONDS.sleep(timeMill)
                vBool = false
            }
        }
        activity?.let {
            (it as MainActivity).sendNecMain(necCodeOk, false)
        }
    }

    private fun lastChannel(){  // тюнер на предыдущий канал
        activity?.let { //recall button
            (it as MainActivity).sendNecMain(0x80BFC13E, true)
        }
        TimeUnit.MILLISECONDS.sleep(170)
        activity?.let { // moveUp button
            (it as MainActivity).sendNecMain(0x80BF7B84, false)
        }
        TimeUnit.MILLISECONDS.sleep(170)
        activity?.let { // OK button
            (it as MainActivity).sendNecMain(0x80BF5BA4, false)
        }
    }

    private fun sendYoutube(steps: Int, code: Long) {
        //var code = code // 5 раз вниз=0x30 или вверх=0x2F
        activity?.let {
            (it as MainActivity).sendNecMain(0xFB38C7, true) //вкл тв-бокса
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        activity?.let {
            (it as MainActivity).sendRC5Main(0x37, false) // обманка RC5 два раза
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        activity?.let {
            (it as MainActivity).sendRC5Main(0x37, false) // обманка RC5 два раза
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        activity?.let {
            (it as MainActivity).sendRC5Main(0x38, false) // откр Source на тв
        }
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        for (i in 0 until steps) {
            activity?.let {
                (it as MainActivity).sendRC5Main(code, false) // ходим по меню Source
            }
            TimeUnit.MILLISECONDS.sleep(timeRC5)
        }
        activity?.let {
            (it as MainActivity).sendRC5Main(0x1B, false) // закр меню на тв (ОК)
        }
    }

    private fun timerStart(s: String) {
        timer.schedule(object : TimerTask() {
            var code = 0x80BFDB24
            override fun run() {
                when (s) {
                    "satRight" -> code = 0x80BF1BE4
                    "satUp" -> code = 0x80BF7B84
                    "satDown" -> code = 0x80BF6B94
                }
                sendNec(code)
            }
        }, 0, 200)
    }

    override fun onDestroy() {
        super.onDestroy()
        timer.cancel()
    }

    override fun onPause() {
        super.onPause()
        timer.cancel()
    }

    private fun sendRC5(codeHex: Long) {
        activity?.let {
            (it as MainActivity).sendRC5Main(codeHex, true)
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun getChannelLists(fileName: String) {
        frChNum.clear()
        frChTitle.clear()
        frChImage.clear()
        val folder: File? = context?.filesDir
        val file = File(folder, fileName)
        var mList = listOf<String>()
        try {
            file.readLines().also { mList = it }
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
        if (mList.size > 5) {
            mList.indices.forEach { i ->
                val iList = mList[i].split(",")
                frChNum.add(iList[0].trim())
                frChTitle.add(iList[1].trim())
                frChImage.add(iList[2].trim())
            }
        } else {
            newChList.indices.forEach { i ->
                val iList = newChList[i].split(",")
                frChNum.add(iList[0].trim())
                frChTitle.add(iList[1].trim())
                frChImage.add(iList[2].trim())
            }
        }
        channelCount = frChNum.size - 1
    }

    private fun startScan(sF: Boolean, sN: Int) {
        scanFlag = sF
        var chNumber = sN
        val st = scanTime!!.toInt() * 60000
        val sp = scanPeriod!!.toInt() * 1000
        if (scanFlag) {
            showToast("Старт автосканирования каналов")
            countDownTimer1 = object : CountDownTimer(st.toLong(), sp.toLong()) {
                override fun onTick(p0: Long) {
                    chNumber += 1
                    showTitle(chNumber.toString())
                    activity?.let {
                        (it as MainActivity).sendNecMain(0x80BF7B84, false)
                    }
                }
                override fun onFinish() {
                    scanFlag = false
                }
            }.apply {
                start()
            }
        } else {
            countDownTimer1?.cancel()
            countDownTimer1 = null
            showToast("Автосканирование остановлено")
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showTitle(chNum: String) {
        var str = "?"
        for ( i in 0 until frChNum.size){
            if (frChNum[i] == chNum){
                str = frChTitle[i]
            }
        }
        binding.tvChannel.text ="$chNum - $str"
    }

    private fun showToast(toastText:String){
        Toast.makeText(activity, toastText, Toast.LENGTH_SHORT).show()
    }
}