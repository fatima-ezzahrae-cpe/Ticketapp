package com.example.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import com.example.test2.R


class FlightAdapter(private val flights: List<Flight>) :
    RecyclerView.Adapter<FlightAdapter.FlightViewHolder>() {

    class FlightViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val airlineText: TextView = itemView.findViewById(R.id.txtAirlineName)
        val fromToText: TextView = itemView.findViewById(R.id.txtFrom)
        val durationText: TextView = itemView.findViewById(R.id.txtDuration)
        val priceText: TextView = itemView.findViewById(R.id.txtPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlightViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fl, parent, false)
        return FlightViewHolder(view)
    }

    override fun onBindViewHolder(holder: FlightViewHolder, position: Int) {
        val flight = flights[position]
        holder.airlineText.text = flight.airline
        holder.fromToText.text = flight.fromTo
        holder.durationText.text = flight.duration
        holder.priceText.text = flight.price

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, TicketActivity::class.java)
            // si tu veux, tu peux passer des infos du vol :
            intent.putExtra("airline", flight.airline)
            intent.putExtra("fromTo", flight.fromTo)
            intent.putExtra("duration", flight.duration)
            intent.putExtra("price", flight.price)
            context.startActivity(intent)
        }

    }

    override fun getItemCount() = flights.size
}
