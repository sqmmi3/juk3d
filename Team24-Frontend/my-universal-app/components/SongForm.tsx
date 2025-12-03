import songService from '@/services/songService';
import React from 'react';
import { Alert, StyleSheet, TextInput, View, TouchableOpacity, Text } from 'react-native';
import JukeboxButton from './JukeBoxButton';

type Props = {
  title: string;
  url: string;
  onChangeTitle: (text: string) => void;
  onChangeUrl: (text: string) => void;
  onClose: () => void;
};

const SongForm: React.FC<Props> = ({
  title,
  url,
  onChangeTitle,
  onChangeUrl,
  onClose
}) => {
  const handleSubmit = async () => {
    try {
      await songService.saveSong({ title, url });
      Alert.alert('Success', 'Song added successfully!');
      onClose();
    } catch (error) {
      Alert.alert('Error', 'Failed to add song. Please try again.');
    }
  };

  return (
    <View style={styles.container}>
      {/* ❌ Close Button */}
      <TouchableOpacity style={styles.closeButton} onPress={onClose}>
        <Text style={styles.closeButtonText}>✕</Text>
      </TouchableOpacity>

      <Text style={styles.label}>Title</Text>
      <TextInput
        placeholder="Title"
        value={title}
        onChangeText={onChangeTitle}
        style={styles.input}
      />

      <Text style={styles.label}>URL</Text>
      <TextInput
        placeholder="URL"
        value={url}
        onChangeText={onChangeUrl}
        style={styles.input}
      />

      <JukeboxButton
        title="Add"
        onPress={handleSubmit}
        color="#c991de"
        changeColor="#d7aee7"
      />
    </View>
  );
};

export default SongForm;

const styles = StyleSheet.create({
  container: {
    gap: 10,
    backgroundColor: 'white',
    padding: 20,
    borderRadius: 12,
    elevation: 5,
    zIndex: 10,
    width: 300,
    maxWidth: '90%',
    position: 'relative',
  },
  input: {
    borderWidth: 1,
    borderColor: 'black',
    padding: 8,
    borderRadius: 6,
    fontSize: 16,
  },
  label: {
    fontWeight: '600',
    fontSize: 16,
  },
  closeButton: {
    position: 'absolute',
    top: 8,
    right: 10,
    zIndex: 20,
    padding: 4,
  },
  closeButtonText: {
    fontSize: 20,
    fontWeight: 'bold',
    color: '#444',
  },
});
