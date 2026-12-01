
package com.example.lamquen_2415053122242

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtTen: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnKiemTra: Button
    private lateinit var btnXoa: Button
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaLuot: TextView

    var luotCuoi_2242: LuotNhan? = null
    private var soThuTu_2242 = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtTen = findViewById(R.id.edtTen)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnKiemTra = findViewById(R.id.btnKiemTra)
        btnXoa = findViewById(R.id.btnXoa)
        txtKetQua = findViewById(R.id.txtKetQua)
        txtMaLuot = findViewById(R.id.txtMaLuot)

        btnKiemTra.setOnClickListener {
            kiemTra_2242()
        }

        btnXoa.setOnClickListener {
            xoa_2242()
        }
    }

    fun kiemTra_2242() {
        val hoTen = edtTen.text.toString().chuanHoaTen_2242()
        val chuoiSoLuong = edtSoLuong.text.toString().trim()

        luotCuoi_2242 = null
        txtKetQua.text = ""
        txtMaLuot.text = ""
        edtTen.error = null
        edtSoLuong.error = null

        var hopLe = true

        if (hoTen.length !in 2..40) {
            edtTen.error = "Tên phải từ 2 đến 40 ký tự"
            hopLe = false
        }

        val soLuong = chuoiSoLuong.toIntOrNull()

        if (soLuong == null || soLuong !in 1..9) {
            edtSoLuong.error = "Số lượng phải là số nguyên từ 1 đến 9"
            hopLe = false
        }

        if (!hopLe || soLuong == null) {
            txtKetQua.text = "Dữ liệu không hợp lệ"
            return
        }

        soThuTu_2242++

        val maLuot = QuyTacPhieu_2242
            .taoMaPhieu_2242(soThuTu_2242)

        luotCuoi_2242 = LuotNhan(
            maluot_2242 = maLuot,
            hoten_2242 = hoTen,
            soluong_2242 = soLuong
        )

        val luot = luotCuoi_2242!!

        txtKetQua.text =
            "Xin chào ${luot.hoten_2242}, số lượng: ${luot.soluong_2242}"

        txtMaLuot.text = "Mã lượt: ${luot.maluot_2242}"
    }

    fun xoa_2242() {
        edtTen.text.clear()
        edtSoLuong.text.clear()

        edtTen.error = null
        edtSoLuong.error = null

        luotCuoi_2242 = null
        txtKetQua.text = ""
        txtMaLuot.text = ""
    }
}
