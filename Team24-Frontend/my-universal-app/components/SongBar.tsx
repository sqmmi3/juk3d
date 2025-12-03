import songService from "@/services/songService";
import { Ionicons } from '@expo/vector-icons';
import { LinearGradient } from 'expo-linear-gradient';
import React, { useEffect, useState } from "react";
import { Image, Pressable, StyleSheet, Text, View } from "react-native";
import AntDesign from '@expo/vector-icons/AntDesign';

interface SongBarProps {
  title?: string,
  duration?: number,
  artists?: string[],
  image?: string
};

const SongBar: React.FC<SongBarProps> = ({ title, duration, artists = [], image }) => {
  const [isPlaying, setIsPlaying] = useState(false);
  const [currentTime, setCurrentTime] = useState(0);

  const togglePlayback = () => {
    songService.pause()
    setIsPlaying(!isPlaying);
  };

  useEffect(() => {
    let timer: ReturnType<typeof setInterval>;

    if (isPlaying) {
      timer = setInterval(() => {
        setCurrentTime(prev => prev + 1);
      }, 1000);
    }

    return () => clearInterval(timer);
  }, [isPlaying]);

  return (
      <LinearGradient
        colors={['#D7E1CC', '#EDF1E7']}
        style={styles.container}
      >
        {image ? (
          <Image source={{ uri: image }} style={styles.image} />
        ) : (
          <View style={[styles.image, styles.placeholder]}>
            <Text style={styles.placeholderText}>🎵</Text>
          </View>
        )}

        <View style={styles.info}>
          <Text style={styles.title}>{title ?? "Unknown title"}</Text>
          <Text style={styles.artists}>{artists.join(', ') || "Unknown Artist"}</Text>
        </View>

        <Text style={styles.duration}>
          {formatTime(Math.max((duration ?? 0) - currentTime, 0))}
        </Text>

        <Pressable onPress= {() => songService.skip()}  style={styles.playButton}>
          <AntDesign name="stepforward" size={24} color="#2F4F4F"/>
        </Pressable>
        <Pressable onPress={togglePlayback} style={styles.playButton}>
          <Ionicons name={isPlaying ? "pause" : "play"} size={24} color="#2F4F4F" />
        </Pressable>
      </LinearGradient>
  );
};

const formatTime = (seconds: number) => {
  const mins = Math.floor(seconds / 60);
  const secs = Math.floor(seconds % 60);
  return `${mins}:${secs < 10 ? '0' : ''}${secs}`;
};

export default SongBar;

const styles = StyleSheet.create({
  wrapper: {
    width: '100%',
  },
  container: {
    flexDirection: 'row',
    alignItems: 'center',
    padding: 12,
    paddingBottom:30,
    borderRadius: 12,
    marginVertical: 6,
    shadowColor: "#000",
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.2,
    shadowRadius: 6,
    elevation: 3,
  },
  image: {
    width: 50,
    height: 50,
    borderRadius: 4,
    marginRight: 12,
    backgroundColor: '#ccc',
    justifyContent: 'center',
    alignItems: 'center'
  },
  placeholder: {
    backgroundColor: '#ccc',
    justifyContent: 'center',
    alignItems: 'center'
  },
  placeholderText: {
    fontSize: 20,
    color: '#666'
  },
  info: {
    flex: 1,
  },
  title: {
    color: 'black',
    fontSize: 16,
    fontWeight: 'bold',
  },
  artists: {
    color: 'gray',
    fontSize: 14,
  },
  duration: {
    color: 'black',
    fontSize: 12,
    marginLeft: 8,
  },
  playButton: {
    borderRadius: 10,
    paddingHorizontal: 5,
    paddingVertical: 6,
    marginLeft: 8,
  },
});
