package com.example.androidapidemo

import android.util.Log
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HorizontalPagerScreen() {
   // Log.i(TAG, "HorizontalPagerScreen: ")
    val pagerState = rememberPagerState(0, 0.2F,pageCount = { 10 })
    HorizontalPager(state = pagerState) { page ->
        ViewPagerItem(page = page)
    }
}

@Preview
@Composable
private fun HorizontalPagerScreenPreview() {
    HorizontalPagerScreen()
}