package com.example.blankapptest

import android.graphics.drawable.InsetDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.core.content.res.ResourcesCompat

class MainActivity : AppCompatActivity() {

  private lateinit var imageView: ImageView

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.main_layout)

    // Find views from the layout
    imageView = findViewById(R.id.insetImageView)

    // Set the default inset to 0 when the activity is created.
    updateImageInset(imageView.layoutParams.height)
    updateImageInset(0)
  }

  /**
   * Updates the ImageView with a new InsetDrawable based on the provided inset value.
   * @param insetPx The inset value in pixels to apply to all sides of the drawable.
   */
  private fun updateImageInset(insetPx: Int) {
    var drawable = ResourcesCompat.getDrawable(imageView.resources, android.R.drawable.sym_def_app_icon, imageView.context.theme);
    // Create an InsetDrawable.
    // This wraps the original drawable with the specified insets.
    val insetDrawable = InsetDrawable(drawable, 0, 0, 0, insetPx);

    // Apply the InsetDrawable to the ImageView.
    imageView.background = insetDrawable;
  }
}


