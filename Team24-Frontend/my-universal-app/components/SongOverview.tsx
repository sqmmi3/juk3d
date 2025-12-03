import React from "react";
import { useState } from "react";
import { StyleSheet, View, Image, Text } from "react-native";

interface SongOverviewProps {
    title?: string,
    artists?: string[],
    duration?: number,
    image?: string
}

const SongOverview: React.FC<SongOverviewProps> = ({ title, duration, artists = [], image }) => {
    const [isPlaying, setIsPlaying] = useState<boolean>(false);
    const [currentTime, setCurrentTime] = useState<number>(0);

    const togglePlayback = () => {
      setIsPlaying(!isPlaying);
    }

    React.useEffect(() => {
      let timer: ReturnType<typeof setInterval>;
    
      if (isPlaying) {
        timer = setInterval(() => {
        setCurrentTime((prev) => prev + 1);
        }, 1000);
      }
    
      return () => {
        clearInterval(timer);
      };
    }, [isPlaying]);

    const formatTime = (seconds: number) => {
      const mins = Math.floor(seconds / 60);
      const secs = Math.floor(seconds % 60);
      return `${mins}:${secs < 10 ? '0' : ''}${secs}`;
    };

    return (
      <View>
        {image ? (
          <Image
            source={{ uri: image }}
            style={styles.image}
          />
        ) : (
          <View style={[styles.image, styles.placeholder]}>
            <Text style={styles.placeholderText}>🎵</Text>
          </View>
        )}
      </View>
      
    );
}

export default SongOverview;

const styles = StyleSheet.create({
  image: {
    width: 250,
    height: 250
  },
  placeholder: {
    backgroundColor: '#ccc',
    justifyContent: 'center',
    alignItems: 'center'
  },
  placeholderText: {
    fontSize: 24,
    color: '#666'
  }
})