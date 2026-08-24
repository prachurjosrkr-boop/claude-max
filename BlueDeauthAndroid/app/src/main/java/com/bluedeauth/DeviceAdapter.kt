package com.bluedeauth

import android.bluetooth.BluetoothDevice
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class DeviceAdapter(context: Context, private val devices: List<BluetoothDevice>) :
    ArrayAdapter<BluetoothDevice>(context, 0, devices) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_device, parent, false)
        val device = getItem(position)!!
        
        view.findViewById<TextView>(R.id.tvName).text = device.name ?: "Unknown"
        view.findViewById<TextView>(R.id.tvAddress).text = device.address
        
        return view
    }
}