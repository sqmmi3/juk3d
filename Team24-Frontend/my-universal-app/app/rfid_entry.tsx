import React, { useState } from 'react';
import { View, Text, TextInput, TouchableOpacity, StyleSheet } from 'react-native';
import { useRouter } from 'expo-router';
import tagService from '@/services/tagService';

export default function RFIDEntryPage() {
  const [rfid, setRfid] = useState('');
  const router = useRouter();

  const handleSubmit = async () => {
    if (!rfid.trim()) return;

    try {
      const checkRFID = await tagService.checkRFID(rfid);

      if (checkRFID.status === 200) {
        console.log(`Tag with RFID: ${rfid} found`);

        router.push(`../register_page?rfid=${rfid}`);
      } else {
        console.log(`No tag found with RFID: ${rfid}`);
      }
    } catch (error) {
      console.log(error);
    }
  };


  return (
    <View style={styles.container}>
      <View style={styles.card}>
        <Text style={styles.label}>Enter RFID</Text>
        <TextInput
          style={styles.input}
          placeholder="Value"
          value={rfid}
          onChangeText={setRfid}
        />
        <TouchableOpacity style={styles.button} onPress={handleSubmit}>
          <Text style={styles.buttonText}>Submit Card Data</Text>
        </TouchableOpacity>
      </View>
    </View>
  );
}


const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#BFD2B8',
    justifyContent: 'center',
    alignItems: 'center',
  },
  card: {
    backgroundColor: 'white',
    borderRadius: 10,
    padding: 20,
    width: 300,
    elevation: 4,
  },
  label: {
    fontSize: 16,
    fontWeight: '500',
    marginBottom: 8,
    textAlign: 'center',
  },
  input: {
    height: 45,
    borderColor: '#ccc',
    borderWidth: 1,
    borderRadius: 8,
    paddingHorizontal: 12,
    marginBottom: 20,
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
});
