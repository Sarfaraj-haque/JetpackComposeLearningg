package com.alex.jetpackcomposelearning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alex.jetpackcomposelearning.ui.theme.bloodRed
import com.alex.jetpackcomposelearning.ui.theme.pinkPussy

@Composable
fun CounterModel(viewModel: StateInComposeViewModel) {
    return Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text("Value==> ${viewModel.count.intValue}", color = bloodRed);
        Row {
            Button(onClick = { viewModel.increment() }) {
                Text("Increment");
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = { viewModel.count.intValue = 0; }) {
                Text("Reset")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = { viewModel.decrement() }) {
                Text("Decrement");
            }
        }
        Text("isTrue => ${viewModel.isTrue.value}")

        Row {
            Button(onClick = { viewModel.toggleIsTrue() }) {
                Text("Toggle isTrue");
            }
        }

//        Text("isTrue => $isTrue");
//        Button(onClick = { isTrue = !isTrue }) {
//            Text("Set is true");
//        }

    }


}

@Composable
@Preview(showSystemUi = true)
fun GreetingPreview() {
}

