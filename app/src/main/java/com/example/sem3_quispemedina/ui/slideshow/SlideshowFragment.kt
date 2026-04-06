package com.example.sem3_quispemedina.ui.slideshow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import android.animation.ObjectAnimator
import com.example.sem3_quispemedina.databinding.FragmentSlideshowBinding
import com.example.sem3_quispemedina.R
class SlideshowFragment : Fragment() {

    private var _binding: FragmentSlideshowBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val slideshowViewModel =
            ViewModelProvider(this).get(SlideshowViewModel::class.java)

        _binding = FragmentSlideshowBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val circulo = root.findViewById<View>(R.id.circuloAnimado)

        val animator = ObjectAnimator.ofFloat(circulo, "translationX", 0f, 500f)
        //---------------------------------
        //Movimiento Vertical
        //val animator = ObjectAnimator.ofFloat(circulo, "translationY", 0f, 500f)
        //--------------------------------
        //Movimiento diagonal
        //val animX = ObjectAnimator.ofFloat(circulo, "translationX", 0f, 500f)
        //val animY = ObjectAnimator.ofFloat(circulo, "translationY", 0f, 500f)

        //animX.duration = 1000
        //animY.duration = 1000

        //animX.start()
        //animY.start()
        //----------------------------------
        animator.duration = 1000
        animator.repeatMode = ObjectAnimator.REVERSE
        animator.repeatCount = ObjectAnimator.INFINITE
        animator.start()

        val textView: TextView = binding.textSlideshow
        slideshowViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}