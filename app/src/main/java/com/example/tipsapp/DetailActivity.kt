package com.example.tipsapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.tipsapp.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_tip_detail)

        val tvDay = findViewById<TextView>(R.id.tvDetailDay)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val ivMainImage = findViewById<ImageView>(R.id.ivDetailImage)
        val ivAdditionalImage = findViewById<ImageView>(R.id.ivAdditionalImage)

        val dayNumber = intent.getIntExtra("tip_day", 1)
        val titleResId = intent.getStringExtra("tip_title")
        val longDescriptionResId = intent.getStringExtra("tip_long_description")
        val imageResId = intent.getIntExtra("tip_image", 0)
        val additionalImageResId = intent.getIntExtra("tip_additional_image", 0)

        tvDay.text = String.format(getString(R.string.day_format), dayNumber)

        titleResId?.let {
            tvTitle.text = getString(
                resources.getIdentifier(it, "string", packageName)
            )
        }

        longDescriptionResId?.let {
            tvDescription.text = getString(
                resources.getIdentifier(it, "string", packageName)
            )
        }

        if (imageResId != 0) {
            ivMainImage.setImageResource(imageResId)
        }

        if (additionalImageResId != 0) {
            ivAdditionalImage.setImageResource(additionalImageResId)
            ivAdditionalImage.visibility = ImageView.VISIBLE
        } else {
            ivAdditionalImage.visibility = ImageView.GONE
        }
    }
}