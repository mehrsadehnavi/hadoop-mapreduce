# Distributed Social Network Analysis using Hadoop MapReduce

## Overview
This project focuses on large-scale data analysis using Hadoop and the MapReduce programming model. It explores social network data to extract meaningful insights such as mutual friendships, friend recommendations, and demographic patterns.

The project is divided into two phases: foundational exercises on small datasets and advanced analytics on real-world large-scale data.

---

## Objectives
- Understand the MapReduce paradigm
- Implement distributed data processing using Hadoop
- Analyze large-scale social network datasets
- Extract graph-based and demographic insights

---

## Technologies
- Hadoop (HDFS, YARN)
- MapReduce
- Java
- Distributed Computing

---

## Dataset Description

### 1. LiveJournal Dataset
- Represents a social network as adjacency lists
- Format: UserID -> Friend1, Friend2, Friend3, ...
  
### 2. Users Metadata
- Contains demographic information:
- Name
- Location
- Age (derived from date of birth)

---

## Project Phases

### Phase 0: Infrastructure Setup
- Hadoop installation and configuration
- (Optional) Multi-node cluster setup:
- 1 Master Node (NameNode, ResourceManager)
- 2 Worker Nodes (DataNode, NodeManager)
- Data replication configuration in HDFS

---

### Phase 1: Basic MapReduce Tasks

#### Task 1: Mutual Friends Detection
- Identify common friends between user pairs

#### Task 2: Location-Based User Analysis
- Group users by location
- Count number of users per location

---

### Phase 2: Advanced Data Analysis

#### 1. Mutual Friends (Large-scale)
- Apply MapReduce logic on real dataset

#### 2. Friend Recommendation System
- Suggest new friends based on number of mutual connections
- Steps:
- Generate candidate pairs
- Count mutual friends
- Rank recommendations

#### 3. Demographic Analysis
- Combine graph data with user metadata
- Analyze users based on:
- Age groups
- Geographic location

---

## Key Concepts Demonstrated
- Distributed data processing
- Graph analytics at scale
- MapReduce design patterns
- Data aggregation and joins
- Scalable recommendation systems

---

## Project Structure
├── dataset/
│ ├── 1/
│ | ├── mutual.txt
│ | ├── userdata.txt
│ ├── 2/
│ | ├── soc-LiveJournal1Adj.txt
│ | ├── userdata.txt
├── src/
│ ├── phase 1/
│ | ├── Location-Based User Analysis/
│ | ├── Mutual Friends Detection/
│ ├── phase 2/
│ | ├── Demographic Analysis/
│ | ├── Friend Recommendation System/
│ | ├── Mutual Friends (Large-scale)/
├── output/
├── README.md


---

## How to Run

### 1. Start Hadoop
start-dfs.sh
start-yarn.sh

### 2. Upload data to HDFS
hdfs dfs -put LiveJournal1Adj.txt /input/

### 3. Run MapReduce job
hadoop jar your-job.jar MainClass /input /output

---

## Results
- Mutual friend relationships extracted
- Ranked friend recommendations generated
- User distribution across locations and age groups analyzed

---

## Author
Mehrsa Dehnavi
