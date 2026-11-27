package com.itq.quickfoxdraw;

import android.Manifest;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.dhaval2404.colorpicker.ColorPickerDialog;
import com.github.dhaval2404.colorpicker.model.ColorShape;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.snackbar.Snackbar;
import com.mihir.drawingcanvas.drawingView;

import java.io.InputStream;
import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {

    private drawingView draw;
    private ImageButton undo, redo, eraser, color, stroke;
    private Button clear, save;
    private RangeSlider rangeSlider;
    private TextView tvBrushSize;
    private View layoutStrokeContainer;

    private static final int STORAGE_PERMISSION_CODE = 100;
    private int selectedColor = Color.BLACK;
    private boolean isEraserMode = false;

    // Feature 7: Activity Result Launcher for Background Photo Import
    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    try (InputStream inputStream = getContentResolver().openInputStream(uri)) {
                        Bitmap importedBitmap = BitmapFactory.decodeStream(inputStream);
                        if (importedBitmap != null) {
                            draw.setBackground(new BitmapDrawable(getResources(), importedBitmap));
                            Toast.makeText(this, getString(R.string.msg_image_imported), Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Log.e("draw", "Error importing image", e);
                        Toast.makeText(this, getString(R.string.msg_image_import_failed), Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Handle System Bar Insets so UI is not obscured by status/navigation bars
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Feature 6 & 7: Top Toolbar Menu Actions
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        if (topAppBar != null) {
            topAppBar.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_import_image) {
                    pickImageLauncher.launch("image/*");
                    return true;
                } else if (id == R.id.action_bg_white) {
                    draw.setBackgroundColor(Color.WHITE);
                    return true;
                } else if (id == R.id.action_bg_dark) {
                    draw.setBackgroundColor(Color.parseColor("#121212"));
                    return true;
                }
                return false;
            });
        }

        // Request storage permissions if needed (for API <= 28)
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
            }
        }

        // Initialize views
        draw = findViewById(R.id.draw_view);
        undo = findViewById(R.id.btn_undo);
        redo = findViewById(R.id.btn_redo);
        eraser = findViewById(R.id.btn_eraser);
        color = findViewById(R.id.btn_color);
        clear = findViewById(R.id.btn_clean);
        stroke = findViewById(R.id.btn_stroke);
        save = findViewById(R.id.btn_save);
        rangeSlider = findViewById(R.id.rangebar);
        tvBrushSize = findViewById(R.id.tv_brush_size);
        layoutStrokeContainer = findViewById(R.id.layout_stroke_container);

        // Feature 3: Initialize Brush Size Badge & Slider
        if (tvBrushSize != null && rangeSlider != null) {
            float initialValue = rangeSlider.getValues().isEmpty() ? 0.5f : rangeSlider.getValues().get(0);
            int calculatedSize = (int) (20 * initialValue);
            tvBrushSize.setText(getString(R.string.txt_brush_size, calculatedSize));
        }

        undo.setOnClickListener(v -> draw.undo());
        redo.setOnClickListener(v -> draw.redo());

        // Feature 1: Eraser Tool
        eraser.setOnClickListener(v -> {
            isEraserMode = !isEraserMode;
            if (isEraserMode) {
                draw.setBrushColor(Color.WHITE);
                Toast.makeText(this, getString(R.string.msg_eraser_enabled), Toast.LENGTH_SHORT).show();
            } else {
                draw.setBrushColor(selectedColor);
            }
        });

        // Feature 4: Clear Canvas Confirmation Dialog
        clear.setOnClickListener(v -> new MaterialAlertDialogBuilder(this)
                .setTitle(getString(R.string.dialog_clear_title))
                .setMessage(getString(R.string.dialog_clear_message))
                .setPositiveButton(getString(R.string.btn_clean), (dialog, which) -> draw.clearDrawingBoard())
                .setNegativeButton(getString(R.string.btn_cancel), null)
                .show());

        // Toggle visibility of the brush size slider & badge
        stroke.setOnClickListener(v -> {
            if (layoutStrokeContainer.getVisibility() == View.VISIBLE) {
                layoutStrokeContainer.setVisibility(View.GONE);
            } else {
                layoutStrokeContainer.setVisibility(View.VISIBLE);
            }
        });

        // Feature 3: Adjust brush size based on slider value & update badge text
        rangeSlider.addOnChangeListener((slider, value, fromUser) -> {
            int size = (int) (20 * value);
            draw.setSizeForBrush(size);
            if (tvBrushSize != null) {
                tvBrushSize.setText(getString(R.string.txt_brush_size, size));
            }
        });

        // Show color picker dialog
        color.setOnClickListener(v ->
                new ColorPickerDialog
                        .Builder(this)
                        .setTitle(getString(R.string.title_choose_color))
                        .setColorShape(ColorShape.SQAURE)
                        .setDefaultColor(selectedColor)
                        .setColorListener((com.github.dhaval2404.colorpicker.listener.ColorListener) (newColor, colorHex) -> {
                            selectedColor = newColor;
                            isEraserMode = false;
                            draw.setBrushColor(selectedColor);
                        })
                        .show()
        );

        // Feature 2: Quick Color Swatches Setup
        setupQuickColorSwatches();

        // Feature 5: Save drawing to storage & show Snackbar with Share action
        save.setOnClickListener(v -> draw.post(() -> {
            Bitmap bitmap = getBitmapFromView(draw);
            Uri imageUri = saveBitmapToStorage(bitmap);

            if (imageUri != null) {
                Log.d("draw", "✅ Image saved at: " + imageUri);
                View container = mainView != null ? mainView : findViewById(android.R.id.content);
                Snackbar.make(container, getString(R.string.msg_image_saved), Snackbar.LENGTH_LONG)
                        .setAction(getString(R.string.btn_share), view -> shareImage(imageUri))
                        .show();
            } else {
                Log.e("draw", "❌ Saving failed!");
                Toast.makeText(this, getString(R.string.msg_image_save_failed), Toast.LENGTH_SHORT).show();
            }
        }));
    }

    // Feature 2: Quick Color Swatches Click Handlers
    private void setupQuickColorSwatches() {
        int[] swatchIds = {
                R.id.swatch_black,
                R.id.swatch_red,
                R.id.swatch_blue,
                R.id.swatch_green,
                R.id.swatch_yellow,
                R.id.swatch_orange,
                R.id.swatch_purple
        };

        int[] swatchColors = {
                Color.parseColor("#000000"),
                Color.parseColor("#E53935"),
                Color.parseColor("#1E88E5"),
                Color.parseColor("#43A047"),
                Color.parseColor("#FDD835"),
                Color.parseColor("#FB8C00"),
                Color.parseColor("#8E24AA")
        };

        for (int i = 0; i < swatchIds.length; i++) {
            View swatchView = findViewById(swatchIds[i]);
            if (swatchView != null) {
                final int colorVal = swatchColors[i];
                swatchView.setOnClickListener(v -> {
                    selectedColor = colorVal;
                    isEraserMode = false;
                    draw.setBrushColor(selectedColor);
                });
            }
        }
    }

    private Bitmap getBitmapFromView(View view) {
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        if (view.getBackground() != null) {
            view.getBackground().draw(canvas);
        } else {
            canvas.drawColor(Color.WHITE);
        }
        view.draw(canvas);
        return bitmap;
    }

    private Uri saveBitmapToStorage(Bitmap bitmap) {
        String filename = "Drawing_" + System.currentTimeMillis() + ".png";
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, filename);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/DrawingApp");
            values.put(MediaStore.Images.Media.IS_PENDING, 1);
        }

        Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if (uri != null) {
            try (OutputStream outputStream = getContentResolver().openOutputStream(uri)) {
                if (outputStream != null) {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    values.clear();
                    values.put(MediaStore.Images.Media.IS_PENDING, 0);
                    getContentResolver().update(uri, values, null, null);
                }
            } catch (Exception e) {
                Log.e("draw", "❌ Error saving image: " + e.getMessage(), e);
                return null;
            }
        }

        return uri;
    }

    private void shareImage(Uri uri) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
        shareIntent.setType("image/png");
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.title_share_via)));
    }
}
