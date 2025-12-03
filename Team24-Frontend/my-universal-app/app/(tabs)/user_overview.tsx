import Header from "@/components/Header";
import UserDetails from "@/components/UserDetails";
import userService from "@/services/userService";
import { useCallback, useEffect, useState } from "react";
import { ScrollView, StyleSheet, TextInput, View } from "react-native";
import { useAuth } from "../context/AuthContext";
import { useRouter } from "expo-router";


function debounce(func: (...args: any[]) => void, wait: number) {
  let timeout: number | undefined;
  return (...args: any[]) => {
    if (timeout !== undefined) {
      clearTimeout(timeout);
    }
    timeout = setTimeout(() => func(...args), wait);
  };
}


const Overview: React.FC = () => {
  const [users, setUsers] = useState<any[]>([]);
  const [searchQuery, setSearchQuery] = useState("");
  const { user } = useAuth();
  const router = useRouter();


  const fetchUsers = async (name = "") => {
    if (user) {
      try {
        const fetchedUsers = await userService.getUsersByName(user.username, name);
        setUsers(fetchedUsers);
      } catch (error) {
        console.error("Failed to fetch users:", error);
      }
    }
  };


  const debouncedFetchUsers = useCallback(debounce(fetchUsers, 100), [user]);

  useEffect(() => {
    debouncedFetchUsers(searchQuery);
  }, [searchQuery, debouncedFetchUsers]);

  useEffect(() => {
    fetchUsers();
  }, [user]);

  return (
    <View style={styles.container}>
      <Header title="User Overview" />

      <TextInput
        style={styles.searchBar}
        placeholder="Search users..."
        value={searchQuery}
        onChangeText={setSearchQuery}
      />

      <ScrollView style={styles.wrapper}>
        <View style={styles.rizz}>
          {users.map((userItem) => (
          <UserDetails
            key={userItem.id || userItem.username}
            name={userItem.username}
            role={userItem.role}
            onPress={() => router.push({
              pathname: "/user/[username]",
              params: { username: userItem.username }
            })}
          />
          ))}
        </View>
      </ScrollView>
    </View>
  );
};

export default Overview;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#BFD2B8",
    paddingBottom: 100,
  },
  searchBar: {
    backgroundColor: "#BFD2B8",
    borderRadius: 8,
    margin: 10,
    paddingHorizontal: 15,
    paddingVertical: 8,
    fontSize: 16,
  },
  wrapper: {
    padding: 5,
    gap: 20,
  },
  rizz: {
    gap: 10,
  },
});