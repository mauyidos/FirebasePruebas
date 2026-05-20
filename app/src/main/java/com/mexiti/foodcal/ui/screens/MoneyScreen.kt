package com.mexiti.foodcal.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.mexiti.foodcal.R
import com.mexiti.foodcal.viewModel.MoneyVM

@Composable
fun MoneyApp(moneyVM: MoneyVM) {
    LaunchedEffect(Unit) {
        moneyVM.fetchData()
    }

    Scaffold(
        topBar = {
            MoneyTopBar(moneyVM)
        }
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceAround
        ) {
            val dataM by moneyVM.dataMoney.collectAsState()
            LazyColumn(
                contentPadding = it
            ) {
                items(dataM) { money -> CardMoneyInfo(money = money, moneyVM = moneyVM) }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoneyTopBar(moneyVM: MoneyVM){
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Dinero a pagar: ${moneyVM.total}",
                style = MaterialTheme.typography.headlineMedium
            )
        },
        modifier = Modifier.fillMaxWidth(),
        colors = TopAppBarDefaults.topAppBarColors(
            titleContentColor = MaterialTheme.colorScheme.onSecondary,
            containerColor = MaterialTheme.colorScheme.onBackground
        )

    )
}