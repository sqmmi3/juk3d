import Header from "@/components/Header";
import React from "react";
import { View } from "react-native";

const SongOverview: React.FC = () => {
    return (
        <View>
            <Header title={"Song"}/>
            <SongOverview/>
        </View>
    )
}

export default SongOverview;