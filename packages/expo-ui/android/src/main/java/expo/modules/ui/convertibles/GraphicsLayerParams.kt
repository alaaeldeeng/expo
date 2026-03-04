package expo.modules.ui.convertibles

import android.graphics.Color
import androidx.compose.animation.core.Spring
import expo.modules.kotlin.records.Field
import expo.modules.kotlin.records.Record
import expo.modules.kotlin.types.Enumerable
import expo.modules.ui.BuiltinShapeRecord

enum class CompositingStrategyType(val value: String) : Enumerable {
  AUTO("auto"),
  OFFSCREEN("offscreen"),
  MODULATE("modulate")
}

internal data class GraphicsLayerParams(
  @Field val rotationX: Float = 0f,
  @Field val rotationY: Float = 0f,
  @Field val rotationZ: Float = 0f,
  @Field val scaleX: Float = 1f,
  @Field val scaleY: Float = 1f,
  @Field val alpha: Float = 1f,
  @Field val translationX: Float = 0f,
  @Field val translationY: Float = 0f,
  @Field val cameraDistance: Float = 8f,
  @Field val shadowElevation: Float = 0f,
  @Field val transformOriginX: Float = 0.5f,
  @Field val transformOriginY: Float = 0.5f,
  @Field val clip: Boolean = false,
  @Field val shape: BuiltinShapeRecord? = null,
  @Field val ambientShadowColor: Color? = null,
  @Field val spotShadowColor: Color? = null,
  @Field val compositingStrategy: CompositingStrategyType? = null,

  @Field val stiffness: Float = Spring.StiffnessMedium,
  @Field val dampingRatio: Float = Spring.DampingRatioNoBouncy
) : Record
