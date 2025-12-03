import { Tabs } from 'expo-router';
import React from 'react';

import { HapticTab } from '@/components/HapticTab';
import { IconSymbol } from '@/components/ui/IconSymbol';
import { Colors } from '@/constants/Colors';
import { useColorScheme } from '@/hooks/useColorScheme';
import FontAwesome from '@expo/vector-icons/FontAwesome';
import FontAwesome6 from '@expo/vector-icons/FontAwesome6';

export default function TabLayout() {
  const colorScheme = useColorScheme();

  return (
    <Tabs
      screenOptions={{
        tabBarActiveTintColor: Colors[colorScheme ?? 'light'].tint,
        headerShown: false,
        tabBarButton: HapticTab,
        tabBarStyle:{ 
          backgroundColor: '#A5B9A0',
          borderTopColor: 'transparent',
          position: 'absolute'
        }
      }}>
      <Tabs.Screen
        name="index"
        options={{
          title: 'Home',
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="house.fill" color={color} />,
        }}
      />
      <Tabs.Screen
        name="music_overview"
        options={{
          title: 'Music Overview',
          tabBarIcon: ({ color }) => <FontAwesome name="music" size={24} color={color} />,
        }}
      />

      <Tabs.Screen
        name="user_overview"
        options={{
          title: 'User Overview',
          tabBarIcon: ({ color }) => <FontAwesome6 name="person" size={24} color={color} />,
        }}
      />
    </Tabs>
  );
}
