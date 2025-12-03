import { useAuth } from '@/app/context/AuthContext';
import { useRouter } from 'expo-router';
import React, { useState } from 'react';
import { View, Text, TextInput, TouchableOpacity, StyleSheet, Switch, Alert } from 'react-native';
import userService from '@/services/userService'

export default function LoginForm() {
  const [username, setUsername] = useState<string>("");
  const [password, setPassword] = useState<string>("");
  const [usernameError, setUsernameError] = useState<string>("");
  const [passwordError, setPasswordError] = useState<string>("");
  const [showPassword, setShowPassword] = useState(false);
  const [isLoading, setIsLoading] = useState(false);

  const router = useRouter();
  const { login } = useAuth(); 

  const clearErrors = () => {
    setUsernameError("");
    setPasswordError("");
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
    } else if (password.length < 6) {
      setPasswordError('Password must be at least 6 characters.');
      isValid = false;
    }

    return isValid;
  }

  const handleLogin = async () => {
    if (!validate()) return;

    setIsLoading(true);
    clearErrors();

    try {
      const success = await login(username, password);
      
      if (success) {
        router.replace('/(tabs)'); 
      } else {
        Alert.alert('Login Failed', 'Invalid username or password');
      }
    } catch (error) {
      console.error('Login error:', error);
      Alert.alert('Error', 'An error occurred during login. Please try again.');
    } finally {
      setIsLoading(false);
    }
  }

  return (
    
    <View style={styles.formContainer}>
      <Text style={styles.label}>Username</Text>
      <TextInput
        style={[styles.input, usernameError ? { borderColor: 'red' } : {}]}
        placeholder="Username"
        placeholderTextColor="#aaa"
        value={username}
        onChangeText={setUsername}
        autoCapitalize="none"
        editable={!isLoading}
      />
      {usernameError && <Text style={styles.errorText}>{usernameError}</Text>}

      <Text style={styles.label}>Password</Text>
      <TextInput
        style={[styles.input, passwordError ? { borderColor: 'red' } : {}]}
        placeholder="Password"
        placeholderTextColor="#aaa"
        secureTextEntry={!showPassword}
        value={password}
        onChangeText={setPassword}
        editable={!isLoading}
      />
      {passwordError && <Text style={styles.errorText}>{passwordError}</Text>}

      <View style={styles.checkboxContainer}>
        <Switch
          value={showPassword}
          onValueChange={setShowPassword}
          trackColor={{ false: '#ccc', true: '#333' }}
          thumbColor={showPassword ? '#fff' : '#fff'}
          disabled={isLoading}
        />
        <Text style={styles.checkboxLabel}>View Password</Text>
      </View>

    <View style={styles.buttonRow}>
      <TouchableOpacity 
        style={[styles.button, isLoading ? { opacity: 0.7 } : {}]} 
        onPress={handleLogin}
        disabled={isLoading}
      >
        <Text style={styles.buttonText}>
          {isLoading ? 'Logging in...' : 'Log in'}
        </Text>
      </TouchableOpacity>
      <TouchableOpacity
        style={[styles.button, { marginLeft: 8 }]}
        onPress={() => router.push('../rfid_entry')}>
        <Text style={styles.buttonText}>Register</Text>
      </TouchableOpacity>
      </View>
    </View>
  );
}

// Keep the same styles as before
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
    position: 'absolute'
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
    flex: 1,
  },
  buttonText: {
    color: '#fff',
    fontWeight: '600',
    fontSize: 16,
  },
  errorText:{
    color: 'red',
    fontSize: 12,
    fontWeight: '600'
  },
  buttonRow: {
  flexDirection: 'row',
  justifyContent: 'flex-start', // or 'space-around', 'space-evenly'
  alignItems: 'center',
  },
});
