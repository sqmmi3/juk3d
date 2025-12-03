import { useLocalSearchParams } from "expo-router";
import React, { useEffect, useState } from "react";
import { View, Text, ScrollView, StyleSheet } from "react-native";
import songService from "@/services/songService";
import SongDetails from "@/components/SongDetails";

type Song = {
  title: string;
  url: string;
};

const UserSongsScreen = () => {
  const { username } = useLocalSearchParams();
  const [songs, setSongs] = useState<Song[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (typeof username === "string") {
      songService
        .getSongs(username)
        .then(setSongs)
        .catch((err) => console.error("Failed to fetch songs:", err))
        .finally(() => setLoading(false));
    }
  }, [username]);

  if (loading) {
    return (
      <View style={styles.centered}>
        <Text>Loading songs...</Text>
      </View>
    );
  }

  return (
    <View style={styles.container}>
      <Text style={styles.searchBar}>Songs collected by {username}</Text>

      <ScrollView style={styles.wrapper}>
        <View style={styles.rizz}>
          {songs.length > 0 ? (
            songs.map((song, index) => (
              <SongDetails key={`${song.title}-${index}`} title={song.title} url={song.url} />
            ))
          ) : (
            <Text style={styles.empty}>No songs found.</Text>
          )}
        </View>
      </ScrollView>
    </View>
  );
};

export default UserSongsScreen;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#BFD2B8"
  },
  searchBar: {
    backgroundColor: "#BFD2B8",
    borderRadius: 8,
    margin: 10,
    paddingHorizontal: 15,
    paddingVertical: 8,
    fontSize: 16,
    fontWeight: "bold",
  },
  wrapper: {
    padding: 5,
    gap: 20,
  },
  rizz: {
    gap: 10,
  },
  centered: {
    flex: 1,
    justifyContent: "center",
    alignItems: "center",
  },
  empty: {
    textAlign: "center",
    marginTop: 40,
    fontStyle: "italic",
    fontSize: 16,
  },
});
