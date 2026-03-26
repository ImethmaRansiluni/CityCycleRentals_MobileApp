package com.example.citycycles;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class ProfileFragment extends Fragment {

    private static final int PICK_IMAGE_REQUEST = 1;

    private ImageView profileImageView;
    private EditText editName, editContact, editPassword;
    private TextView emailTextView;
    private RadioGroup genderRadioGroup;
    private Button saveProfileButton;
    private Uri selectedImageUri;
    private DBHelper dbHelper;
    private User currentUser;

    public ProfileFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        profileImageView = view.findViewById(R.id.profileImageView);
        editName = view.findViewById(R.id.editName);
        editContact = view.findViewById(R.id.editContact);
        editPassword = view.findViewById(R.id.editPassword);
        emailTextView = view.findViewById(R.id.emailTextView);
        genderRadioGroup = view.findViewById(R.id.genderRadioGroup);
        saveProfileButton = view.findViewById(R.id.saveProfileButton);

        TextView logoutTextView = view.findViewById(R.id.logout);

        logoutTextView.setOnClickListener(v -> {
            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.remove("user_id");
            editor.apply();

            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            requireActivity().finish();
        });

        dbHelper = new DBHelper(getContext());

        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        int userId = sharedPreferences.getInt("user_id", -1);

        if (userId != -1) {
            currentUser = dbHelper.getUserById(userId);
            if (currentUser != null) {
                displayUserProfile();
            }
        } else {
            Toast.makeText(getContext(), "User not logged in", Toast.LENGTH_SHORT).show();
        }

        profileImageView.setOnClickListener(v -> openFileChooser());

        saveProfileButton.setOnClickListener(v -> saveUserProfile());

        return view;
    }

    private void displayUserProfile() {
        editName.setText(currentUser.getName());
        editContact.setText(currentUser.getContact());
        editPassword.setText(currentUser.getPassword());
        emailTextView.setText(currentUser.getEmail());

        if ("Male".equalsIgnoreCase(currentUser.getGender())) {
            ((RadioButton) genderRadioGroup.getChildAt(0)).setChecked(true);
        } else {
            ((RadioButton) genderRadioGroup.getChildAt(1)).setChecked(true);
        }

        if (currentUser.getProfileImage() != null) {
            byte[] profileImageBytes = currentUser.getProfileImage();
            Bitmap bitmap = BitmapFactory.decodeByteArray(profileImageBytes, 0, profileImageBytes.length);
            profileImageView.setImageBitmap(bitmap);
        }
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            profileImageView.setImageURI(selectedImageUri);
        }
    }

    private void saveUserProfile() {
        String name = editName.getText().toString();
        String contact = editContact.getText().toString();
        String password = editPassword.getText().toString();
        String gender = ((RadioButton) genderRadioGroup.findViewById(genderRadioGroup.getCheckedRadioButtonId())).getText().toString();

        byte[] image = null;
        if (selectedImageUri != null) {
            try {
                InputStream inputStream = getActivity().getContentResolver().openInputStream(selectedImageUri);
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                image = byteArrayOutputStream.toByteArray();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        boolean isUpdated = dbHelper.updateUser(currentUser.getId(), name, contact, gender, password, image);

        if (isUpdated) {
            Toast.makeText(getContext(), "Profile updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getContext(), "Failed to update profile", Toast.LENGTH_SHORT).show();
        }
    }
}