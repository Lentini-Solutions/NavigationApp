package com.example.jcnavigationapp.components
import android.content.Context
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Timer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.jcnavigationapp.R

@Composable
fun CustomImage(
    modifier: Modifier = Modifier,
    context: Context,
    urlImage: String,
    animated: Boolean,
    contentDescription: String? = null,
    imageSize: Int = R.dimen.size_img_avatar,
    isRoundedImage: Boolean = false,
    isViewProfile: Boolean = true,
    shape: Shape = CircleShape
){
    AsyncImage(
        model = ImageRequest.Builder(context)
            .data(urlImage)
            .crossfade(animated)
            .build(),
        contentDescription = contentDescription,
        placeholder = rememberVectorPainter(Icons.Default.Timer),
        error = rememberVectorPainter(Icons.Default.Error),
        contentScale = ContentScale.Crop,
        modifier = if(isRoundedImage) modifier
            .size(dimensionResource(imageSize))
            .clip(shape) else Modifier
            .size(
                if(isViewProfile)
                    dimensionResource(imageSize)
                else dimensionResource(R.dimen.img_list_size)
            )
    )
}