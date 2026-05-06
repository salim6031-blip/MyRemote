package com.sssh.myremotes

import android.content.Context
import android.content.SharedPreferences
import android.os.*
import android.os.Environment.getExternalStorageDirectory
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.sssh.myremotes.databinding.ActivityMainBinding
import com.sssh.myremotes.databinding.NumberPadBinding
import com.sssh.myremotes.databinding.SetupDialogBinding
import com.sssh.myremotes.fragments.Fragment1
import com.sssh.myremotes.fragments.Fragment2
import com.sssh.myremotes.fragments.Fragment3
import com.sssh.myremotes.fragments.Fragment4
import com.sssh.myremotes.fragments.Fragment5
import com.sssh.myremotes.fragments.Fragment6
import com.sssh.myremotes.fragments.FragmentCombi
import com.sssh.myremotes.fragments.FragmentNeoline
import com.sssh.myremotes.fragments.NovexFragment
import com.sssh.myremotes.fragments.SmartFragment
import com.sssh.myremotes.fragments.VpAdapter
import com.sssh.myremotes.ir.ConsumerIrManager
import com.sssh.myremotes.ir.IrCommand
import java.io.BufferedWriter
import java.io.File
import java.io.IOException
import java.io.OutputStreamWriter
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var layoutBinding: SetupDialogBinding
    private lateinit var layoutBinding2: NumberPadBinding
    private lateinit var adapter: VpAdapter
    private lateinit var fragList: List<Fragment>
    private var toggle = true
    private lateinit var pref: SharedPreferences
    private var countDownTimer: CountDownTimer? = null
    private var countDownTimer1: CountDownTimer? = null
    private lateinit var manager: ConsumerIrManager

    private var combiSatPultBool = true
    private var combiSmartPultBool = true
    private var satPultBool = true
    //private var dexpPultBool = true
    private var iptvPultBool = true
    private var hisensePultBool = true
    private var lgPultBool = true
    private var btPultBool = true
    private var smartPultBool = true
    private var neolineBool = true
    private var novexBool = true

    private var scanTime = "900"
    private var scanPeriod = "12"
    private var stepCount = "5"
    private val necNumCode = listOf(
        0x80BF59A6, 0x80BF718E, 0x80BF619E, 0x80BFF10E, 0x80BF49B6,
        0x80BFE11E, 0x80BFC936, 0x80BF6996, 0x80BF41BE, 0x80BFE916
    )
    private val necCodeOk = 0x80BF5BA4
    private val timeMill = 50L

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        manager = ConsumerIrManager.getSupportConsumerIrManager(this)
        pref = getSharedPreferences("MyPref", MODE_PRIVATE)
        fragmentsInit()
        binding.setupBtn.setOnClickListener { openAlertDialog() }
        binding.exitBtn.setOnClickListener { finish() }
    }

    private fun fragmentsInit() {
        getSettings()
        fragList = listOf()
        if (iptvPultBool) fragList = fragList + Fragment1.newInstance() //IPTV
        if (combiSmartPultBool) fragList = fragList + SmartFragment.newInstance()  // SMART
        if (hisensePultBool) fragList = fragList + Fragment3.newInstance() // Hisense-TV
        if (lgPultBool) fragList = fragList + Fragment5.newInstance() // LG TV
        if (combiSatPultBool) fragList = fragList + FragmentCombi.newInstance(scanTime, scanPeriod, stepCount) // SAT
        if (smartPultBool) fragList = fragList + Fragment4.newInstance() // Android-Box
        if (satPultBool) fragList = fragList + Fragment2.newInstance() // Tuner
        if (btPultBool) fragList = fragList + Fragment6.newInstance() // BT колонка
        if (neolineBool) fragList = fragList + FragmentNeoline.newInstance() // вентилятор
        if (novexBool) fragList = fragList + NovexFragment.newInstance() // смарт ТВ Novex32_219

        var fragListTitles = listOf<String>()
        if (iptvPultBool) fragListTitles = fragListTitles + "IPTV"
        if (combiSmartPultBool) fragListTitles = fragListTitles + "SMART"
        if (hisensePultBool) fragListTitles = fragListTitles + "Hisense-TV"
        if (lgPultBool) fragListTitles = fragListTitles + "LG-TV"
        if (combiSatPultBool) fragListTitles = fragListTitles + "SAT"
        if (smartPultBool) fragListTitles = fragListTitles + "Android-Box"
        if (satPultBool) fragListTitles = fragListTitles + "Тюнер"
        if (btPultBool) fragListTitles = fragListTitles + "BT колонка"
        if (neolineBool) fragListTitles = fragListTitles + "NEOLINE"
        if (novexBool) fragListTitles = fragListTitles + "NOVEX-TV"

        //if (dexpPultBool) fragListTitles = fragListTitles + "DEXP"

        // ("IPTV","Hisense-TV","LG-TV","SAT","Android-Box","Тюнер","BT колонка")
        adapter = VpAdapter(this, fragList)
        binding.vp2.adapter = adapter
        TabLayoutMediator(binding.tb, binding.vp2) { tab, pos ->
            tab.text = fragListTitles[pos]
        }.attach()
    }

    private fun openAlertDialog() {
        layoutBinding = SetupDialogBinding.inflate(LayoutInflater.from(this))
        val builder: AlertDialog.Builder = AlertDialog.Builder(this)
        builder.setView(layoutBinding.root)
        val dialog: AlertDialog = builder.create()
        dialog.setTitle("Введите значения")
        dialog.show()
        layoutBinding.edScanTime.setText(scanTime)
        layoutBinding.edScanPeriod.setText(scanPeriod)
        layoutBinding.edMenuSteps.setText(stepCount)
        layoutBinding.combi1CheckBox.isChecked = combiSatPultBool
        layoutBinding.combi2CheckBox.isChecked = combiSmartPultBool
        layoutBinding.satCheckBox.isChecked = satPultBool
        layoutBinding.smartCheckBox.isChecked = smartPultBool
        layoutBinding.hisenseCheckBox.isChecked = hisensePultBool
        layoutBinding.lgCheckBox.isChecked = lgPultBool
        layoutBinding.btCheckBox.isChecked = btPultBool
        layoutBinding.iptvCheckBox.isChecked = iptvPultBool
        layoutBinding.neolineCheckBox.isChecked = neolineBool
        layoutBinding.novexCheckBox.isChecked = novexBool


        layoutBinding.saveBtn.setOnClickListener {
            scanTime = layoutBinding.edScanTime.text.toString()
            scanPeriod = layoutBinding.edScanPeriod.text.toString()
            stepCount = layoutBinding.edMenuSteps.text.toString()
            combiSatPultBool = layoutBinding.combi1CheckBox.isChecked
            combiSmartPultBool = layoutBinding.combi2CheckBox.isChecked
            satPultBool = layoutBinding.satCheckBox.isChecked
            smartPultBool = layoutBinding.smartCheckBox.isChecked
            hisensePultBool = layoutBinding.hisenseCheckBox.isChecked
            lgPultBool = layoutBinding.lgCheckBox.isChecked
            btPultBool = layoutBinding.btCheckBox.isChecked
            iptvPultBool = layoutBinding.iptvCheckBox.isChecked
            neolineBool = layoutBinding.neolineCheckBox.isChecked
            novexBool = layoutBinding.novexCheckBox.isChecked

            saveSettings(
                scanTime,
                scanPeriod,
                stepCount,
                combiSatPultBool,
                combiSmartPultBool,
                satPultBool,
                smartPultBool,
                hisensePultBool,
                lgPultBool,
                btPultBool,
                iptvPultBool,
                neolineBool,
                novexBool
            )
            getSettings()
            fragmentsInit()
            dialog.dismiss()
        }
        layoutBinding.importBtn.setOnClickListener {
            importFile()
            dialog.dismiss()
        }
        layoutBinding.cancelBtn.setOnClickListener {
            dialog.dismiss()
        }
    }

    fun openMainNumPadDialog() {
        var chNumber = "___"
        layoutBinding2 = NumberPadBinding.inflate(LayoutInflater.from(this))
        val builder2: AlertDialog.Builder = AlertDialog.Builder(this)
        builder2.setView(layoutBinding2.root)
        val dialog: AlertDialog = builder2.create()
        dialog.setTitle("Номер канала -    $chNumber")
        dialog.show()
        layoutBinding2.apply {
            val buttonsList = listOf(num0, num1, num2, num3, num4, num5, num6, num7, num8, num9)
            for (i in 0..9) {
                buttonsList[i].setOnClickListener {
                    if (chNumber == "___") chNumber = ""
                    chNumber += (i).toString()
                    if (chNumber.length > 4) chNumber = (i).toString()
                    dialog.setTitle("Номер канала -    $chNumber")
                }
            }
        }
        layoutBinding2.deleteBtn.setOnClickListener {
            chNumber = "---"
            dialog.setTitle("Номер канала -    $chNumber")
        }
        layoutBinding2.numOK.setOnClickListener {
            if (chNumber != "---") {
                vibrator(this)
                sendNecSplit(chNumber)
                dialog.dismiss()
            }
        }
        layoutBinding2.numBack.setOnClickListener {
            dialog.dismiss()
        }
    }

    private fun getSettings() = with(binding) {
        val st = pref.getString("scanTime", "60")
        if (st != null) {
            if (st.isNotEmpty()) scanTime = st
        }
        val sp = pref.getString("scanPeriod", "12")
        if (sp != null) {
            if (sp.isNotEmpty()) scanPeriod = sp
        }
        val stC = pref.getString("stepCount", "5")
        if (stC != null) {
            if (stC.isNotEmpty()) stepCount = stC
        }
        val pult1 = pref.getString("combiSatPultBool", "true")
        if (pult1 != null) {
            if (pult1.isNotEmpty()) combiSatPultBool = pult1.toBoolean()
        }
        val pult2 = pref.getString("combiSmartPultBool", "true")
        if (pult2 != null) {
            if (pult2.isNotEmpty()) combiSmartPultBool = pult2.toBoolean()
        }
        val pult3 = pref.getString("satPultBool", "true")
        if (pult3 != null) {
            if (pult3.isNotEmpty()) satPultBool = pult3.toBoolean()
        }
        val pult4 = pref.getString("smartPultBool", "true")
        if (pult4 != null) {
            if (pult4.isNotEmpty()) smartPultBool = pult4.toBoolean()
        }
        val pult5 = pref.getString("hisensePultBool", "true")
        if (pult5 != null) {
            if (pult5.isNotEmpty()) hisensePultBool = pult5.toBoolean()
        }
        val pult6 = pref.getString("lgPultBool", "true")
        if (pult6 != null) {
            if (pult6.isNotEmpty()) lgPultBool = pult6.toBoolean()
        }
        val pult7 = pref.getString("btPultBool", "true")
        if (pult7 != null) {
            if (pult7.isNotEmpty()) btPultBool = pult7.toBoolean()
        }
        val pult8 = pref.getString("iptvPultBool", "true")
        if (pult8 != null) {
            if (pult8.isNotEmpty()) iptvPultBool = pult8.toBoolean()
        }
        val pult9 = pref.getString("neolineBool", "true")
        if (pult9 != null) {
            if (pult9.isNotEmpty()) neolineBool = pult9.toBoolean()
        }
        val pult10 = pref.getString("novexBool", "true")
        if (pult10 != null) {
            if (pult10.isNotEmpty()) novexBool = pult10.toBoolean()
        }
    }

    private fun saveSettings(
        scanTime: String,
        scanPeriod: String,
        stepCount: String,
        combiSatPultBool: Boolean,
        combiSmartPultBool: Boolean,
        satPultBool: Boolean,
        smartPultBool: Boolean,
        hisensePultBool: Boolean,
        lgPultBool: Boolean,
        btPultBool: Boolean,
        iptvBool: Boolean,
        neolineBool: Boolean,
        novexBool: Boolean
    ) {
        val editor = pref.edit()
        editor.putString("scanTime", scanTime)
        editor.putString("scanPeriod", scanPeriod)
        editor.putString("stepCount", stepCount)
        editor.putString("combiSatPultBool", combiSatPultBool.toString())
        editor.putString("combiSmartPultBool", combiSmartPultBool.toString())
        editor.putString("satPultBool", satPultBool.toString())
        editor.putString("hisensePultBool", hisensePultBool.toString())
        editor.putString("smartPultBool", smartPultBool.toString())
        editor.putString("lgPultBool", lgPultBool.toString())
        editor.putString("btPultBool", btPultBool.toString())
        editor.putString("iptvPultBool", iptvBool.toString())
        editor.putString("neolineBool", neolineBool.toString())
        editor.putString("novexBool", novexBool.toString())
        editor.apply()
    }

    fun sendNecMain(code: Long, vibro: Boolean) {
        if (vibro) vibrator(context = this)
        val necCommand = IrCommand.NEC.buildNEC(32, code.toInt())
        manager.transmit(necCommand)
    }

    fun sendRC5Main(codeHex: Long, vibro: Boolean) {
        if (vibro) vibrator(context = this)
        var code = codeHex
        if (toggle) code += 0x800L
        manager.transmit(IrCommand.RC5.buildRC5(12, code))
        toggle = !toggle
    }

    fun sendNeoMain(code: String, vibro: Boolean) {
        if (vibro) vibrator(context = this)
        var packet = intArrayOf() // Начинаем с пустого массива
        for (bit in code) {
            packet = if (bit == '1') {
                packet.plus(1350).plus(350) // Добавляем 1350 и 350 - импульсы для 1
            } else {
                packet.plus(500).plus(1200) // Добавляем 500 и 1200 -  импульсы для 0
            }
        }
        for (i in 1..4) {
            manager.transmit(38000, packet) // посылаем IR пакет 4 раза для надежноси
        }
    }

    fun vibrator(context: Context) {  // Vibrate for 50 milliseconds
        val time = 30L
        if (Build.VERSION.SDK_INT >= 26) {
            (context.getSystemService(VIBRATOR_SERVICE) as Vibrator).vibrate(
                VibrationEffect.createOneShot(time, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            (context.getSystemService(VIBRATOR_SERVICE) as Vibrator).vibrate(time)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
        countDownTimer = null
        countDownTimer1?.cancel()
        countDownTimer1 = null
    }

    fun sendNecSplit(channelNum: String) {
        val numArr = channelNum.split("")
        for (i in numArr.indices) {
            if (numArr[i].isNotEmpty()) {
                val num = numArr[i].toInt()
                sendNecMain(necNumCode[num], false)
                TimeUnit.MILLISECONDS.sleep(timeMill)
            }
        }
        sendNecMain(necCodeOk, false)
    }

    private fun importFile() {
        val filename = "chlist.csv"
        var tempList = listOf<String>()
        val filepath: File = getExternalStorageDirectory()
        val dir = File(filepath.absolutePath.toString() + "/Download/")
        val file = File(dir, filename)
        try {
            tempList = file.bufferedReader().useLines {
                it.toList()
            }
        } catch (e: IOException) {
            Toast.makeText(this, "Файл chlist.csv не найден или нет разрешения", Toast.LENGTH_SHORT)
                .show()
            e.printStackTrace()
        }
        if (tempList.size > 5) {
            try {
                val bw = BufferedWriter(OutputStreamWriter(openFileOutput(filename, MODE_PRIVATE)))
                for (element in tempList) {
                    bw.write(element + "\n")
                }
                bw.close()
                Toast.makeText(this, "Список каналов обновлен", Toast.LENGTH_SHORT).show()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }
}