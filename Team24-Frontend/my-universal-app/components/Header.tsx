import { useRouter } from "expo-router";
import React from "react";
import { Pressable, StyleSheet, Text, TouchableOpacity, View, ViewStyle } from "react-native";

interface HeaderProps {
  title: string;
  onBackPress?: () => void;
  rightElement?: React.ReactNode;
  containerStyle?: ViewStyle;
}

const Header: React.FC<HeaderProps> = ({ title, onBackPress, rightElement, containerStyle }) => {
  const router = useRouter();

  return (
    <View style={[styles.container, containerStyle]}>
      
      <View style={styles.leftSide}>
      {onBackPress && (
          <TouchableOpacity onPress={onBackPress}>
            <Text style={styles.button}>←</Text>
          </TouchableOpacity>
        )}
      </View>
      <View style={styles.titleWrapper}>
        <Text style={styles.title}>{title}</Text>
      </View>

      <Pressable onPress={() => console.log("stop pressing me I dont do anything")}style={styles.rightSide}>
        {rightElement}
      </Pressable>
    </View>
  );
};

export default Header;

const styles = StyleSheet.create({
  container: {
    height: 100,
    backgroundColor: '#A5B9A0',
    flexDirection: 'row',
    alignItems: 'flex-end',
    justifyContent: 'space-between',
    paddingHorizontal: 20,
    paddingBottom: 15,
  },
  leftSide: {
    width: 60,
    alignItems: 'flex-start',
    justifyContent: 'center',
  },
  rightSide: {
    width: 60,
    alignItems: 'flex-end',
    justifyContent: 'center',
  },
  titleWrapper: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  title: {
    fontSize: 18,
    fontWeight: '600',
  },
  button: {
    fontSize: 20,
  },
  logo: {
    width: 40,
    height: 40,
  },
});
