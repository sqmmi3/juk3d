import Header from "@/components/Header";
import JukeboxButton from "@/components/JukeBoxButton";
import SongDetails from "@/components/SongDetails";
import SongForm from "@/components/SongForm";
import songService from "@/services/songService";
import { useEffect, useState } from "react";
import { View, ScrollView, StyleSheet, TextInput } from "react-native";
import { useAuth } from "../context/AuthContext";

const shortenUrl = (fullUrl: string) => {
  try {
    const url = new URL(fullUrl);
    let path = url.pathname;
    path = path.replace(/^\/uploads\//, "");
    return `OKD/${path}`;
  } catch {
    return fullUrl;
  }
};

const Overview: React.FC = () => {
  const [visibility, setVisibility] = useState<boolean>(false);
  const [title, setTitle] = useState<string>("");
  const [url, setUrl] = useState<string>("");
  const [searchTerm, setSearchTerm] = useState<string>("");
  const [songs, setSongs] = useState<any[]>([]);
  const { user } = useAuth();

  const fetchSongs = async () => {
    if (user) {
      try {
        const fetchedSongs = await songService.getSongs(user.username);
        setSongs(fetchedSongs);
      } catch (error) {
        console.error("Failed to fetch songs:", error);
      }
    }
  };

  useEffect(() => {
    fetchSongs();
  }, [user]);

  const openSongForm = () => {
    setTitle("");
    setUrl("");
    setVisibility(true);
  };

  const closeSongForm = () => {
    setVisibility(false);
    fetchSongs();
  };

  const filteredSongs = songs.filter((song) =>
    song.title.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
  <View style={styles.container}>
    <Header title="Songs Overview" />

    <TextInput
      placeholder="Search songs..."
      placeholderTextColor="black"
      value={searchTerm}
      onChangeText={setSearchTerm}
      style={styles.searchInput}
    />

    <ScrollView style={styles.wrapper}>
      <View style={styles.rizz}>
        {filteredSongs.map((song, index) => (
          <SongDetails key={index} title={song.title} url={shortenUrl(song.url)} />
        ))}

        <JukeboxButton
          title={"Add Song"}
          color={"#c991de"}
          changeColor={"#d7aee7"}
          onPress={openSongForm}
        />
      </View>
    </ScrollView>

    {visibility && (
      <View style={styles.overlay}>
        <SongForm
          title={title}
          url={url}
          onChangeTitle={setTitle}
          onChangeUrl={setUrl}
          onClose={closeSongForm}
        />
      </View>
    )}
  </View>
);
};

export default Overview;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#BFD2B8',
    paddingBottom: 100,
  },
  wrapper: {
    padding: 5,
    gap: 20,
  },
  searchInput: {
  backgroundColor: '#A5B9A0', // Match your soft green
  marginHorizontal: 15,
  marginVertical: 12,
  borderRadius: 25,
  paddingHorizontal: 20,
  paddingVertical: 10,
  fontSize: 16,
  color: '#2d2d2d',
  elevation: 2,
  },

  overlay: {
    position: "absolute",
    top: 0,
    left: 0,
    right: 0,
    bottom: 0,
    backgroundColor: 'rgba(0,0,0,0.3)',
    justifyContent: 'center',
    alignItems: 'center',
    zIndex: 999,
  },
  rizz: {
    gap: 10,
  },
});
