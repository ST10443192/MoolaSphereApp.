package com.example.moolasphereapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.moolasphereapp.data.Debt
import com.example.moolasphereapp.databinding.ItemDebtBinding

class DebtAdapter(
    private val debtList: List<Debt>,
    private val onSettleClick: (Debt) -> Unit
) : RecyclerView.Adapter<DebtAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemDebtBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDebtBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val debt = debtList[position]
        holder.binding.txtName.text = debt.debtorName
        holder.binding.txtAmount.text = "R${debt.amount}"

        // Set the click listener
        holder.binding.btnSettle.setOnClickListener {
            onSettleClick(debt)
        }
    }
    override fun getItemCount(): Int = debtList.size
}