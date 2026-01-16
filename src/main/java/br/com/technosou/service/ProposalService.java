package br.com.technosou.service;

import br.com.technosou.dto.ProposalDetailsDTO;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;


public interface ProposalService {

    ProposalDetailsDTO getProposalDetailsById(@PathParam("id") long proposalId);

    Response createProposal(ProposalDetailsDTO proposalDetailsDTO);

    Response removeProposal(long id);
}
