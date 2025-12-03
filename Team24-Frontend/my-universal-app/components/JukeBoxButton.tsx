// components/JukeboxButton.tsx
import React, { useState } from 'react';
import { Text, StyleSheet, Pressable } from 'react-native';
import Animated, {
  useSharedValue,
  useAnimatedStyle,
  withTiming,
  withSequence,
  Easing,
} from 'react-native-reanimated';

interface JukeboxButtonProps {
  title: string;
  onPress?: () => void;
  color: string;
  changeColor: string;
}

const JukeboxButton: React.FC<JukeboxButtonProps> = ({ title, onPress, color, changeColor }) => {
  const scale = useSharedValue(1);
  const colorProgress = useSharedValue(0);

  const animatedStyle = useAnimatedStyle(() => {
    const backgroundColor = colorProgress.value
      ? changeColor
      : color;

    return {
      transform: [{ scale: scale.value }],
      backgroundColor,
    };
  });

  const handlePress = () => {
    scale.value = withSequence(
      withTiming(0.95, { duration: 100, easing: Easing.out(Easing.ease) }),
      withTiming(1, { duration: 150, easing: Easing.out(Easing.bounce) })
    );

    colorProgress.value = 1;
    setTimeout(() => {
      colorProgress.value = 0;
    }, 300);

    onPress?.();
  };

  return (
    <Pressable onPress={handlePress}>
      <Animated.View style={[styles.button, animatedStyle]}>
        <Text style={styles.text}>{title}</Text>
      </Animated.View>
    </Pressable>
  );
};

export default JukeboxButton;

const styles = StyleSheet.create({
  button: {
    paddingVertical: 14,
    paddingHorizontal: 32,
    borderRadius: 30,
    alignItems: 'center',
    justifyContent: 'center',
    margin: 10,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 3 },
    shadowOpacity: 0.25,
    shadowRadius: 4,
    elevation: 5,
  },
  text: {
    color: 'white',
    fontSize: 16,
    fontWeight: 'bold',
  },
});
