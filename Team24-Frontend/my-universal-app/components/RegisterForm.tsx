import { useRouter, useLocalSearchParams } from 'expo-router';
import React, { useState } from 'react';
import { View, Text, TextInput, TouchableOpacity, StyleSheet, Switch } from 'react-native';
import userService from '@/services/userService';

export default function RegisterForm() {
  const { rfid } = useLocalSearchParams<{ rfid: string }>();
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [password2, setPassword2] = useState("");
  const [usernameError, setUsernameError] = useState("");
  const [passwordError, setPasswordError] = useState("");
  const [generalError, setGeneralError] = useState("");
  const [successMessage, setSuccessMessage] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const router = useRouter();

  const clearErrors = () => {
    setUsernameError("");
    setPasswordError("");
    setGeneralError("");
    setSuccessMessage("");
  };

  const validate = () => {
    let isValid = true;
    clearErrors();

    if (!username.trim()) {
      setUsernameError('Username is required.');
      isValid = false;
    }

    if (!password.trim()) {
      setPasswordError('Password is required.');
      isValid = false;
    }

    if (password !== password2) {
      setPasswordError('The passwords do not match.');
      isValid = false;
    }

    return isValid;
  };

  const handleRegister = async () => {
    clearErrors();

    if (!validate()) return;

    const newUser = { username, password, rfid };

    try {
      const response = await userService.register(newUser);

      if (response.status === 201) {
        const user = await response.json();
        setSuccessMessage("Registered successfully! Redirecting...");
        
        setTimeout(() => {
          router.replace('/(tabs)');
        }, 2000);
      } else {
        const errorData = await response.json();
        setGeneralError(errorData.message || "Registration failed. Please try again.");
      }
    } catch (error: any) {
      setGeneralError(error.message || "An unexpected error occurred during registration.");
    }
  };

  return (
    <View style={styles.formContainer}>
      <Text style={styles.label}>Username</Text>
      <TextInput
        style={styles.input}
        placeholder="Username"
        placeholderTextColor="#aaa"
        value={username}
        onChangeText={setUsername}
      />
      {usernameError && <Text style={styles.errorText}>{usernameError}</Text>}

      <Text style={styles.label}>Password</Text>
      <TextInput
        style={styles.input}
        placeholder="Password"
        placeholderTextColor="#aaa"
        secureTextEntry={!showPassword}
        value={password}
        onChangeText={setPassword}
      />
      {passwordError && <Text style={styles.errorText}>{passwordError}</Text>}

      <Text style={styles.label}>Confirm password</Text>
      <TextInput
        style={styles.input}
        placeholder="Password"
        placeholderTextColor="#aaa"
        secureTextEntry={!showPassword}
        value={password2}
        onChangeText={setPassword2}
      />

      <View style={styles.checkboxContainer}>
        <Switch
          value={showPassword}
          onValueChange={setShowPassword}
          trackColor={{ false: '#ccc', true: '#333' }}
          thumbColor={showPassword ? '#fff' : '#fff'}
        />
        <Text style={styles.checkboxLabel}>View Password</Text>
      </View>

      {generalError !== "" && (
        <Text style={styles.generalErrorText}>{generalError}</Text>
      )}

      {successMessage !== "" && (
        <Text style={styles.successText}>{successMessage}</Text>
      )}

      <TouchableOpacity style={styles.button} onPress={handleRegister}>
        <Text style={styles.buttonText}>Register</Text>
      </TouchableOpacity>
    </View>
  );
}

const styles = StyleSheet.create({
  formContainer: {
    width: '100%',
    maxWidth: 320,
    backgroundColor: '#A5B9A0',
    padding: 20,
    borderRadius: 10,
    elevation: 4,
    borderColor: "#5e695b",
    borderWidth: 2,
    position: 'absolute',
  },
  label: {
    fontSize: 16,
    fontWeight: '500',
    marginBottom: 6,
    marginTop: 12,
  },
  input: {
    height: 45,
    borderColor: '#ddd',
    borderWidth: 1,
    borderRadius: 8,
    paddingHorizontal: 12,
    backgroundColor: '#fff',
  },
  checkboxContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginTop: 16,
    marginBottom: 24,
  },
  checkboxLabel: {
    marginLeft: 8,
    fontSize: 16,
  },
  button: {
    backgroundColor: '#2D2D2D',
    paddingVertical: 14,
    borderRadius: 8,
    alignItems: 'center',
  },
  buttonText: {
    color: '#fff',
    fontWeight: '600',
    fontSize: 16,
  },
  errorText: {
    color: 'red',
    fontSize: 12,
    fontWeight: '600',
  },
  generalErrorText: {
    color: 'red',
    fontSize: 14,
    fontWeight: '600',
    marginBottom: 12,
    textAlign: 'center',
  },
  successText: {
    color: 'green',
    fontSize: 14,
    fontWeight: '600',
    marginBottom: 12,
    textAlign: 'center',
  },
});