package com.example.fragmento

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.fragmento.databinding.FragmentABinding


class FragmentA : Fragment() {

    //A variavel binding contará a instancia do Fragment A
    private var _binding: FragmentABinding? = null
    // a propriedade get retorna a intanci do objeto de forma seguro
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_a, container, false)
    }
}