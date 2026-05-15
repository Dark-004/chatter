package com.example.chatter.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chatter.R;
import com.example.chatter.adapters.MessageAdapter;
import com.example.chatter.models.Message;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    EditText messageBox;

    Button sendBtn;

    ArrayList<Message> messageList;

    MessageAdapter adapter;

    FirebaseDatabase database;

    DatabaseReference reference;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_chat);

        recyclerView=findViewById(R.id.chatRecycler);

        messageBox=findViewById(R.id.messageBox);

        sendBtn=findViewById(R.id.sendBtn);

        auth=FirebaseAuth.getInstance();

        database=FirebaseDatabase.getInstance();

        reference=database.getReference("messages");

        messageList=new ArrayList<>();

        adapter=new MessageAdapter(messageList, auth.getUid());

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(adapter);

        /* RECEIVE REALTIME MESSAGES */

        reference.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(
                    @NonNull DataSnapshot snapshot) {

                messageList.clear();

                for(DataSnapshot dataSnapshot
                        : snapshot.getChildren()){

                    Message message=
                            dataSnapshot.getValue(
                                    Message.class
                            );

                    messageList.add(message);
                }

                adapter.notifyDataSetChanged();

                recyclerView.scrollToPosition(
                        messageList.size()-1
                );
            }

            @Override
            public void onCancelled(
                    @NonNull DatabaseError error) {

            }
        });

        /* SEND MESSAGE */

        sendBtn.setOnClickListener(v -> {

            String text=messageBox.getText()
                    .toString();

            if(text.isEmpty()) return;

            String senderId=
                    auth.getCurrentUser().getUid();

            Message message=
                    new Message(text,senderId);

            reference.push().setValue(message);

            messageBox.setText("");
        });
    }
}
