package com.example.moolasphereapp.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.moolasphereapp.data.Envelope
import com.example.moolasphereapp.databinding.ItemEnvelopeBinding

class EnvelopeAdapter(private val envelopeList: List<Envelope>) :
    RecyclerView.Adapter<EnvelopeAdapter.ViewHolder>() {

    // This links the layout file (item_envelope.xml) to the Adapter
    class ViewHolder(val binding: ItemEnvelopeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEnvelopeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    // 2. THIS IS WHERE YOUR CODE GOES:
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val envelope = envelopeList[position]

        // Your code snippet fits perfectly here!
        val percentage = ((envelope.spentAmount / envelope.totalAllocated) * 100).toInt()
        holder.binding.progressBar.progress = percentage

        if (envelope.remainingAmount <= 0) {
            holder.binding.txtStatus.text = "Complete"
            holder.binding.txtStatus.setTextColor(Color.parseColor("#008000"))
        } else {
            holder.binding.txtStatus.text = "Outstanding: R${envelope.remainingAmount}"
            holder.binding.txtStatus.setTextColor(Color.parseColor("#4A4A4A"))
        }
    }

    override fun getItemCount(): Int = envelopeList.size
}