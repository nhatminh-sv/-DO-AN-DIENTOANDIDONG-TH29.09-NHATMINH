package com.example.highlandcoffe

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CoffeeActivity : AppCompatActivity() {

    private lateinit var sharedPref: android.content.SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coffee)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Highland Coffee"

        sharedPref = getSharedPreferences("OrderInfo", MODE_PRIVATE)

        findViewById<Button>(R.id.btnBacXiu).setOnClickListener {
            checkSavedInfo("Bạc xỉu", 39000)
        }

        findViewById<Button>(R.id.btnTraDao).setOnClickListener {
            checkSavedInfo("Trà Đào", 39000)
        }

        findViewById<Button>(R.id.btnTraLoHoi).setOnClickListener {
            checkSavedInfo("Trà Lô Hội", 39000)
        }

        findViewById<Button>(R.id.btnMachiato).setOnClickListener {
            checkSavedInfo("Machiato", 50000)
        }

        findViewById<Button>(R.id.btnCacao).setOnClickListener {
            checkSavedInfo("Cacao", 45000)
        }

        findViewById<Button>(R.id.btnMatcha).setOnClickListener {
            checkSavedInfo("Matcha Đá Xay", 50000)
        }

        findViewById<Button>(R.id.btnThanTre).setOnClickListener {
            checkSavedInfo("Than Tre", 45000)
        }

        findViewById<Button>(R.id.btnTraVai).setOnClickListener {
            checkSavedInfo("Trà Vải", 39000)
        }
    }

    // 🔥 Kiểm tra đã lưu thông tin chưa
    private fun checkSavedInfo(productName: String, price: Int) {

        val savedName = sharedPref.getString("name", "")
        val savedPhone = sharedPref.getString("phone", "")
        val savedAddress = sharedPref.getString("address", "")

        if (!savedAddress.isNullOrEmpty()) {

            AlertDialog.Builder(this)
                .setTitle("Xác nhận thông tin")
                .setMessage(
                    "Tên: $savedName\n" +
                            "SĐT: $savedPhone\n" +
                            "Địa chỉ: $savedAddress\n\n" +
                            "Bạn có muốn thay đổi thông tin không?"
                )
                .setPositiveButton("Thay đổi") { _, _ ->
                    showOrderDialog(productName, price)
                }
                .setNegativeButton("Tiếp tục") { _, _ ->
                    showSuccessDialog(productName, 1, price)
                }
                .show()

        } else {
            showOrderDialog(productName, price)
        }
    }

    // 🔥 Form nhập thông tin
    private fun showOrderDialog(productName: String, price: Int) {

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Đặt hàng: $productName")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)

        val nameInput = EditText(this)
        nameInput.hint = "Nhập tên"
        layout.addView(nameInput)

        val phoneInput = EditText(this)
        phoneInput.hint = "Nhập số điện thoại"
        phoneInput.inputType = InputType.TYPE_CLASS_PHONE
        layout.addView(phoneInput)

        val addressInput = EditText(this)
        addressInput.hint = "Nhập địa chỉ giao hàng"
        layout.addView(addressInput)

        val quantityInput = EditText(this)
        quantityInput.hint = "Nhập số lượng"
        quantityInput.inputType = InputType.TYPE_CLASS_NUMBER
        layout.addView(quantityInput)


        builder.setView(layout)

        builder.setPositiveButton("Đặt hàng") { _, _ ->

            val name = nameInput.text.toString()
            val phone = phoneInput.text.toString()
            val address = addressInput.text.toString()
            val quantityStr = quantityInput.text.toString()

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || quantityStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            } else {

                val quantity = quantityStr.toInt()
                val total = quantity * price

                // 🔥 Lưu thông tin
                val editor = sharedPref.edit()
                editor.putString("name", name)
                editor.putString("phone", phone)
                editor.putString("address", address)
                editor.apply()

                showSuccessDialog(productName, quantity, total)
            }
        }

        builder.setNegativeButton("Hủy", null)
        builder.show()
    }

    // 🔥 Thông báo thành công
    private fun showSuccessDialog(productName: String, quantity: Int, total: Int) {

        AlertDialog.Builder(this)
            .setTitle("Thông báo")
            .setMessage(
                "Đặt hàng thành công!\n\n" +
                        "Sản phẩm: $productName\n" +
                        "Số lượng: $quantity\n" +
                        "Tổng tiền: ${total}đ\n\n" +
                        "Đơn sẽ được giao tới bạn trong ít phút tới.\n" +
                        "Xin cảm ơn!"
            )
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}



